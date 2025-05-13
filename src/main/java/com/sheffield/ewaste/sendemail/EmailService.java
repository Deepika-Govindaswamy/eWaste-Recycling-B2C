package com.sheffield.ewaste.sendemail;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(EmailContent content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ewastercom610306@gmail.com");
        message.setTo(content.getEmailTo());
        message.setSubject(content.getSubject());
        message.setText(content.getBody());
        mailSender.send(message);
    }
}