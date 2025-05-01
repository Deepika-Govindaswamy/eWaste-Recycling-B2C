package com.sheffield.ewaste.dataretrieval;

import com.sheffield.ewaste.dataretrieval.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailTests {
    @Autowired
    private EmailService emailService;

    @Test
    void testSendEmail() {
//        emailService.DataRetrievalConfirm(null);
    }

}
