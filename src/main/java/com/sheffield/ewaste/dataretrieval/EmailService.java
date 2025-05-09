package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.homepage.SubscriptionEmailContent;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

/**
 * Service for sending email confirmations after successful data retrieval payment.
 */
@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private static final String FROM_ADDRESS = "ewastercom610306@gmail.com";

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendDataRetrievalConfirmation(EmailContent content) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(FROM_ADDRESS);
        message.setTo(content.getEmailTo());
        message.setSubject(content.getEmailSubject());
        message.setText(content.getEmailBody());

        try {
            mailSender.send(message);
            System.out.println("✅ Email successfully sent to: " + content.getEmailTo());
        } catch (Exception e) {
            System.err.println("❌ Failed to send email to " + content.getEmailTo());
            e.printStackTrace();
        }
    }

    public void sendSubscriptionConfirmation(SubscriptionEmailContent content) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom("ewastercom610306@gmail.com");
            message.setTo(content.getEmailTo());
            message.setSubject(content.emailSubject());
            message.setText(content.emailContent());
            mailSender.send(message);
            System.out.println("Subscription email sent to: " + content.getEmailTo());
        } catch (Exception e) {
            System.err.println("Failed to send subscription email to " + content.getEmailTo() + ": " + e.getMessage());
        }
    }
}