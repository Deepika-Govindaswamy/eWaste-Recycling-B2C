package com.sheffield.ewaste.search;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;

/**
 * tell Spring boot this is a service layer
 */
@Service
public class GoogleSearchService {
    /**
     * api key
     */
    @Value("${google.api.key}")
    private String apiKey;

    /**
     * search engine id
     */
    @Value("${google.custom-search.cx}")
    private String engineID;

    /**
     * general search request
     */
    @Value("${google.custom-search.url}")
    private String generalSearchRequest;

    /**
     * search the excepting value via custom search api
     * @param keyword device owner's device info
     * @return suggestion of the device
     * @throws Exception network error
     */
    public String search(String keyword) throws Exception {
        /**
         * formal keyword
         */
        String keywordEncoded = URLEncoder.encode(keyword, "UTF-8");

        /**
         * create url
         */
        String url = String.format(generalSearchRequest+"?key=%s&cx=%s&q=%s", apiKey, engineID, keywordEncoded);

        RestTemplate restTemplate = new RestTemplate();
        String jsonResponse = restTemplate.getForObject(url, String.class);

        return jsonResponse;
    }
}
