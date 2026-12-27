package com.module5.notification_service.mail;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailSenderService {

    private final JavaMailSender mailSender;
    private final String from;

    public MailSenderService(JavaMailSender mailSender,
                             @Value("${spring.mail.username}") String from) {
        this.mailSender = mailSender;
        this.from = from;
    }

    public void sendWelcome(String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("Добро пожаловать!");
        message.setText("""
                Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан:
                %s!
                """.formatted(name));
        mailSender.send(message);
    }

    public void sendGoodbye(String to, String name) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(from);
        message.setTo(to);
        message.setSubject("До новых встреч!");
        message.setText("Здравствуйте! Ваш аккаунт был удалён, " + name);
        mailSender.send(message);
    }
}
