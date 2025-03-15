package com.sheffield.ewaste;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.DirtiesContext;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * test device owner controller
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class DeviceOwnerControllerTest {
    @Autowired
    TestRestTemplate restTemplate;

    /**
     * device owner should get suggestion about rare device
     */
    @Test
    void shouldReturnRareSuggestion(){
        /**
         * test connection
         */
        ResponseEntity<String> response = restTemplate.getForEntity("/devOwner/device_form/rare",String.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        String expectedSuggestion = "You can sell you rare devices in below list (list to be determined~)";
        assertThat(response.getBody()).isEqualTo(expectedSuggestion);
    }
}
