package com.sheffield.ewaste.search_device_value;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

/**
 * tell Spring boot this is a service layer
 */
@Service
public class SearchDeviceValueService {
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
     * there is no need to add a search limit, it seems google default limit in 10
     * @param keyword device owner's device info
     * @return suggestion of the device
     * @throws Exception network error
     */
    public List<SearchDeviceValueResult> search(String keyword) throws Exception {
        /**
         * formal keyword
         */
        String keywordEncoded = URLEncoder.encode(keyword, "UTF-8");

        /**
         * create url
         */
        String url = String.format(generalSearchRequest
                +"?key=%s&cx=%s&q=%s",
                apiKey,
                engineID,
                keywordEncoded);

        /**
         * send via restTemplate
         */
        RestTemplate restTemplate = new RestTemplate();
        String jsonResponse = restTemplate.getForObject(url, String.class);

        //use jackson parse jsonResponse automatically //remember keep the parameter same
        return parseJsonResponse(jsonResponse);
    }

    /**
     * parse json response to a search result
     * example for image url
     * "pagemap": {
     *           "cse_thumbnail": [
     *             {
     *               "src": "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQnKUXg0uecoP7XdfqBhNOk6UaOPU7Oaar4m27dG7sf4zhmogpt9Ryn4-U&s",
     *               "width": "225",
     *               "height": "225"
     *             }
     * @param jsonResponse the custom google search return response
     * @return search result
     * @throws JsonProcessingException parse error
     */
    private List<SearchDeviceValueResult> parseJsonResponse(String jsonResponse) throws JsonProcessingException {
        /**
         * Deserialization the json
         */
        ObjectMapper objectMapper = new ObjectMapper();

        /**
         * split the json and extract the items to create research list
         */
        JsonNode jsonNode = objectMapper.readTree(jsonResponse);
        JsonNode itemsNode = jsonNode.get("items");

        List<SearchDeviceValueResult> searchDeviceValueResults = new ArrayList<>();

        for(JsonNode item: itemsNode) {
            //extract each search result in item
            SearchDeviceValueResult searchDeviceValueResult = new SearchDeviceValueResult();
            searchDeviceValueResult.setTitle(item.get("title").asText());
            searchDeviceValueResult.setLink(item.get("link").asText());
            searchDeviceValueResult.setSnippet(item.get("snippet").asText());

            //split item and extract image url if available//make sure it cope every single letter
            JsonNode pagemapNode = item.path("pagemap");
            if(pagemapNode.has("cse_image")) {
                JsonNode cseImageNode = pagemapNode.path("cse_image").get(0);
                if(cseImageNode != null) {
                    searchDeviceValueResult.setImageUrl(cseImageNode.path("src").asText());
                }
            }

            searchDeviceValueResults.add(searchDeviceValueResult);
        }

        return searchDeviceValueResults;
    }
}
