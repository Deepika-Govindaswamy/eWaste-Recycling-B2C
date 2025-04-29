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

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void DataRetrievalConfirm(EmailContent emailContent) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("ewastercom610306@gmail.com");
        message.setTo(emailContent.getEmailTo());
        message.setSubject(emailContent.emailSubject());
        message.setText(emailContent.emailContent());
        mailSender.send(message);
    }
}
