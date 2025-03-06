package com.sheffield.ewaste;

import com.jayway.jsonpath.DocumentContext;
import com.jayway.jsonpath.JsonPath;
import net.minidev.json.JSONArray;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;

import javax.swing.text.Document;
import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.annotation.DirtiesContext.*;

/**
 * Yiming Li
 * 06/03/2025
 * Test functions of staff controller
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class StaffControllerTest {
    @Autowired
    TestRestTemplate restTemplate;

    /**
     * a test to see what will the fetchAllDeviceOwner return
     */
    @Test
    void shouldReturnASortedDeviceOwnerList(){
        /**
         * 06032025
         * failed because mysql configure
         */
        ResponseEntity<String> response = restTemplate.getForEntity("/staff/all-device-owners",String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
