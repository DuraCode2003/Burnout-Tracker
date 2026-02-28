package duranka.bt.core.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendEmailAlert(String studentEmail, String message) {
        // In a real application, inject JavaMailSender. For now, mock it.
        System.out.println("=========================================================");
        System.out.println("MOCK EMAIL SENT TO: " + studentEmail);
        System.out.println("MESSAGE: " + message);
        System.out.println("=========================================================");
    }
}
