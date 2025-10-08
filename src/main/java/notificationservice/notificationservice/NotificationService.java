package notificationservice.notificationservice;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class NotificationService {

    private final JavaMailSender mailSender;
    @KafkaListener(topics = "restaurant-topic", groupId = "notification-group")
    public void listenRestaurantEvent(RestaurantEvent event) {
        log.info("New restaurant created: {}", event.getName());

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("receiver@gmail.com");
        message.setSubject("New Restaurant Created");
        message.setText("A new restaurant has been created: " + event.getName());

        mailSender.send(message);
    }
}
