package com.sheffield.ewaste.data_retrieval;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * the class to send email when device owner paid the data retrieval fee
 */
@Service
public class EmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail; //the email sender

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void dataRetrievalConfirm(String to, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject("subject");
        message.setText(text);
        mailSender.send(message);
    }
}
