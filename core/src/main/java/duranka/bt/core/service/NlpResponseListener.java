package duranka.bt.core.service;

import duranka.bt.core.config.RabbitMQConfig;
import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.repository.DailyCheckInRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class NlpResponseListener {

    private final DailyCheckInRepository checkInRepository;
    private final AlertTriggerService alertTriggerService;

    public NlpResponseListener(DailyCheckInRepository checkInRepository, AlertTriggerService alertTriggerService) {
        this.checkInRepository = checkInRepository;
        this.alertTriggerService = alertTriggerService;
    }

    @RabbitListener(queues = RabbitMQConfig.NLP_RESPONSE_QUEUE)
    @Transactional
    public void receiveNlpResponse(Map<String, Object> response) {
        try {
            String checkInIdStr = (String) response.get("checkInId");
            Double sentimentScore = (Double) response.get("sentimentScore");
            List<String> flagsList = (List<String>) response.get("flags");
            String flags = String.join(",", flagsList);

            UUID checkInId = UUID.fromString(checkInIdStr);
            DailyCheckIn checkIn = checkInRepository.findById(checkInId)
                    .orElseThrow(() -> new IllegalArgumentException("CheckIn not found"));

            checkIn.setNlpSentimentScore(sentimentScore);
            checkIn.setNlpFlags(flags);
            checkInRepository.save(checkIn);

            // Now evaluate for alerts based on the NLP result + baseline
            alertTriggerService.evaluateAndTrigger(checkIn);

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error processing NLP response message");
        }
    }
}
