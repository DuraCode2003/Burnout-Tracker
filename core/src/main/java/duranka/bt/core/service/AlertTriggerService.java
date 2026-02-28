package duranka.bt.core.service;

import duranka.bt.core.entity.Alert;
import duranka.bt.core.entity.DailyCheckIn;
import duranka.bt.core.entity.Student;
import duranka.bt.core.enums.AlertTier;
import duranka.bt.core.repository.AlertRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlertTriggerService {

    private final AlertRepository alertRepository;
    private final NotificationService notificationService;

    public AlertTriggerService(AlertRepository alertRepository, NotificationService notificationService) {
        this.alertRepository = alertRepository;
        this.notificationService = notificationService;
    }

    @Transactional
    public void evaluateAndTrigger(DailyCheckIn checkIn) {
        Student student = checkIn.getStudent();
        if (!student.isBaselineEstablished()) {
            return; // Not enough data to trigger alerts based on baseline deviation yet
        }

        AlertTier tierToTrigger = null;
        String alertMessage = "";

        boolean hasNegativeSentiment = checkIn.getNlpFlags() != null
                && checkIn.getNlpFlags().contains("NEGATIVE_SENTIMENT");
        boolean hasCrisisKeyword = checkIn.getNlpFlags() != null
                && checkIn.getNlpFlags().contains("CRISIS_KEYWORD_DETECTED");

        // Rule 3: Red Flag
        if (hasCrisisKeyword) {
            tierToTrigger = AlertTier.RED;
            alertMessage = "Your recent check-ins suggest you might be in crisis. Please contact the campus counseling center immediately: 1-800-273-8255.";
        }
        // Rule 2: Orange Flag
        else if (hasNegativeSentiment && checkIn.getEnergyLevel() < student.getBaselineEnergy() - 2) {
            tierToTrigger = AlertTier.ORANGE;
            alertMessage = "Your scores suggest you're heading toward burnout. Want to talk to a peer listener?";
        }
        // Rule 1: Yellow Flag
        else if (checkIn.getEnergyLevel() < student.getBaselineEnergy()
                && checkIn.getMoodLevel() < student.getBaselineMood()) {
            tierToTrigger = AlertTier.YELLOW;
            alertMessage = "Hey, you've had a rough day. Here's a 5-minute breathing exercise resource.";
        }

        if (tierToTrigger != null) {
            Alert alert = new Alert(student, tierToTrigger, alertMessage);
            alertRepository.save(alert);

            if (tierToTrigger == AlertTier.RED || tierToTrigger == AlertTier.ORANGE) {
                notificationService.sendEmailAlert(student.getEmail(), alertMessage);
            }
        }
    }
}
