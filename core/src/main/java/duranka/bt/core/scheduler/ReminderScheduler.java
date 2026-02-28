package duranka.bt.core.scheduler;

import duranka.bt.core.service.NotificationService;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class ReminderScheduler {

    private final NotificationService notificationService;

    public ReminderScheduler(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    // Run every day at 8:00 PM to remind students to log their day
    @Scheduled(cron = "0 0 20 * * *")
    public void sendDailyReminders() {
        System.out.println("Executing Daily Reminder Job at 8:00 PM...");

        // Mocking the behavior for the MVP
        // In reality, we would query the database for students who haven't checked in
        // today.
        notificationService.sendEmailAlert("all-students@university.edu",
                "Don't forget to take 60 seconds to log your Burnout Tracker metrics today!");
    }

    // Run every Sunday at midnight to calculate university heatmap
    @Scheduled(cron = "0 0 0 * * SUN")
    public void calculateWeeklyAggregations() {
        System.out.println("Executing Weekly Aggregation Job...");

        // Here we would run complex queries to aggregate anonymized data
        // and optionally save it to a separate reporting table or cache.
    }
}
