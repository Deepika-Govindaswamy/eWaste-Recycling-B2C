package com.sheffield.ewaste;


import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * the property configure should copy to test environment or do like this, the mistake kill one hour of mine :-(
 * @TestPropertySource(properties = {
 *         "stripe.api.test-private-key=test_key",
 *         "google.custom-search.cx=test_cx",
 *         "google.custom-search.url=http://test.url"
 * })
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GoogleSearchTests {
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
        ResponseEntity<String> response = restTemplate.getForEntity("/device_suggestion/value/rare",String.class);
        Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);

        String expectedSuggestion = "You can sell you rare devices in below list (list to be determined)";
        Assertions.assertThat(response.getBody()).isEqualTo(expectedSuggestion);
    }

    @Test
    void shouldReturnExceptingValueList(){
        ResponseEntity<String> createResponse = restTemplate.getForEntity("/device_suggestion/value/current", String.class);
        Assertions.assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.OK);

        System.out.println(createResponse.getHeaders().getLocation().getPath());
    }
}
