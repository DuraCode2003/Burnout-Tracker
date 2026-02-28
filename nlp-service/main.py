from fastapi import FastAPI
from pydantic import BaseModel
from textblob import TextBlob
import pika
import threading
import json
import logging

logging.basicConfig(level=logging.INFO)
logger = logging.getLogger(__name__)

app = FastAPI(title="Burnout Tracker NLP Service")

class SentimentRequest(BaseModel):
    text: str
    
class SentimentResponse(BaseModel):
    sentiment_score: float
    flags: list[str]

@app.get("/")
def read_root():
    return {"status": "NLP Service is up and running"}

@app.post("/analyze-sentiment", response_model=SentimentResponse)
def analyze_sentiment(request: SentimentRequest):
    return process_text(request.text)

def process_text(text: str) -> dict:
    blob = TextBlob(text)
    # sentiment polarity ranges from -1.0 (very negative) to 1.0 (very positive)
    score = blob.sentiment.polarity
    
    flags = []
    if score < -0.3:
        flags.append("NEGATIVE_SENTIMENT")
    
    # Simple keyword checking for crisis
    lower_text = text.lower()
    crisis_keywords = ["give up", "can't take it", "worthless", "burnout"]
    if any(kw in lower_text for kw in crisis_keywords):
        flags.append("CRISIS_KEYWORD_DETECTED")
        
    return {
        "sentiment_score": score,
        "flags": flags
    }

# Mock RabbitMQ Consumer (to be expanded later)
def start_rabbitmq_consumer():
    try:
        connection = pika.BlockingConnection(pika.ConnectionParameters(host='localhost', port=5672, credentials=pika.PlainCredentials('user', 'password')))
        channel = connection.channel()
        
        # We will listen on this queue for tasks from Spring Boot
        channel.queue_declare(queue='nlp.request.queue', durable=True)
        
        def callback(ch, method, properties, body):
            logger.info(f"Received from RabbitMQ: {body}")
            try:
                data = json.loads(body)
                text = data.get("text", "")
                result = process_text(text)
                
                # Publish back to a response queue (Spring Boot listens to this)
                response_data = {
                    "checkInId": data.get("checkInId"),
                    "sentimentScore": result["sentiment_score"],
                    "flags": result["flags"]
                }
                
                channel.basic_publish(
                    exchange='',
                    routing_key='nlp.response.queue',
                    body=json.dumps(response_data)
                )
                logger.info(f"Published response: {response_data}")
            except Exception as e:
                logger.error(f"Error processing message: {e}")
                
        channel.basic_consume(queue='nlp.request.queue', on_message_callback=callback, auto_ack=True)
        logger.info('Started RabbitMQ consumer. Waiting for messages...')
        channel.start_consuming()
    except Exception as e:
        logger.error(f"Failed to connect to RabbitMQ: {e}")

@app.on_event("startup")
def startup_event():
    # Start RabbitMQ consumer in a background thread
    consumer_thread = threading.Thread(target=start_rabbitmq_consumer, daemon=True)
    consumer_thread.start()

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
