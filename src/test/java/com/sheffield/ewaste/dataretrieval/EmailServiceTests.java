package com.sheffield.ewaste.dataretrieval;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTests {
    @Autowired
    private EmailService emailService;

    @Test
    void testSendEmail() {
        EmailContent emailContent=new EmailContent(
                "your@email.com",
                "Double.toString(amount)",
                "dataType",
                "dataSize",
                "dataDuration",
                "secureLink");
        emailService.sendDataRetrievalConfirmation(emailContent);
    }

}
