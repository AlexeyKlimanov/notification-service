package com.module5.notification_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.module5.notification_service.dto.UserEvent;
import com.module5.notification_service.mail.MailSenderService;

@Component
public class NotificationConsumer {

    private final MailSenderService mailSenderService;

    public NotificationConsumer(MailSenderService mailSenderService) {
        this.mailSenderService = mailSenderService;
    }

    @KafkaListener(topics = "user-created-events", groupId = "demo-group")
    public void handleUserEvent(UserEvent event) {
        mailSenderService.sendWelcome(event.email(), event.name());
    }

    @KafkaListener(topics = "user-deleted-events", groupId = "demo-group")
    public void handleUserDeleted(UserEvent event) {
        mailSenderService.sendGoodbye(event.email(), event.name());
    }

}
