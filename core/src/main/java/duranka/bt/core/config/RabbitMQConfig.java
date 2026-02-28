package duranka.bt.core.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String NLP_EXCHANGE = "burnout.nlp.exchange";
    public static final String NLP_REQUEST_QUEUE = "nlp.request.queue";
    public static final String NLP_RESPONSE_QUEUE = "nlp.response.queue";

    @Bean
    public Queue requestQueue() {
        return new Queue(NLP_REQUEST_QUEUE, true);
    }

    @Bean
    public Queue responseQueue() {
        return new Queue(NLP_RESPONSE_QUEUE, true);
    }

    @Bean
    public TopicExchange nlpExchange() {
        return new TopicExchange(NLP_EXCHANGE);
    }

    @Bean
    public Binding requestBinding(Queue requestQueue, TopicExchange nlpExchange) {
        return BindingBuilder.bind(requestQueue).to(nlpExchange).with("nlp.request.key");
    }

    @Bean
    public Binding responseBinding(Queue responseQueue, TopicExchange nlpExchange) {
        return BindingBuilder.bind(responseQueue).to(nlpExchange).with("nlp.response.key");
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        final RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(jsonMessageConverter());
        return rabbitTemplate;
    }
}
