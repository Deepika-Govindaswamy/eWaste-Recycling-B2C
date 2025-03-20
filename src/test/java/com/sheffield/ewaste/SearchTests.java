package com.sheffield.ewaste;


import com.sheffield.ewaste.device_value.SearchResult;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * the property configure should copy to test environment or do like this, the mistake kill one hour of mine :-(
 * @TestPropertySource(properties = {
 *         "stripe.api.test-private-key=test_key",
 *         "google.custom-search.cx=test_cx",
 *         "google.custom-search.url=http://test.url"
 * })
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class SearchTests {
    @Autowired
    TestRestTemplate restTemplate;

    @Test
    void shouldReturnExceptingValueList(){
        String url = "/device_suggestion/value/rare?deviceName=iPhone15 secondhand apple";
        ResponseEntity<List<SearchResult>> response = restTemplate
                //refer the type is List<SearchResult>
                .exchange(
                        url,
                        HttpMethod.GET,
                        null,
                        //used to retain type information when run
                        new ParameterizedTypeReference<List<SearchResult>>() {}
                );

        Assertions.assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
    }
}
