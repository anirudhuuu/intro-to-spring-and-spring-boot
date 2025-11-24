package in.anirudhjwala.module1Introduction.impl;

import in.anirudhjwala.module1Introduction.NotificationService;
import org.springframework.stereotype.Component;

@Component
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS... " + message);
    }
}
