package com.sheffield.ewaste.dataretrieval;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * the class to send email when device owner paid the data retrieval fee
 */
@Service
public class EmailService {
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendDataRetrievalConfirmation(EmailContent emailContent) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("ewastercom610306@gmail.com");
            message.setTo(emailContent.getEmailTo());
            message.setSubject(emailContent.emailSubject());
            message.setText(emailContent.emailContent());
            mailSender.send(message);
            System.out.println("Email sent to: " + emailContent.getEmailTo());
        } catch (Exception e) {
            System.err.println("Failed to send email to " + emailContent.getEmailTo() + ": " + e.getMessage());
        }
    }
}
