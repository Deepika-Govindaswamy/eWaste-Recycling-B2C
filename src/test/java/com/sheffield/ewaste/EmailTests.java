package com.sheffield.ewaste;

import com.sheffield.ewaste.data_retrieval.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailTests {
    @Autowired
    private EmailService emailService;

    @Test
    void testSendEmail() {
        emailService.DataRetrievalConfirm("yli685@Sheffield.ac.uk", "ORDER_123testest");
    }

}
