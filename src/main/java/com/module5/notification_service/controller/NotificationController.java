package com.module5.notification_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.module5.notification_service.dto.UserEvent;
import com.module5.notification_service.mail.MailSenderService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final MailSenderService mailSenderService;

    public NotificationController(MailSenderService mailSenderService) {
        this.mailSenderService = mailSenderService;
    }

    @PostMapping("/user-created")
    public ResponseEntity<Void> userCreated(@RequestBody UserEvent event) {
        mailSenderService.sendWelcome(event.email(), event.name());
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/user-deleted")
    public ResponseEntity<Void> userDeleted(@RequestBody UserEvent event) {
        mailSenderService.sendGoodbye(event.email(), event.name());
        return ResponseEntity.accepted().build();
    }
}

