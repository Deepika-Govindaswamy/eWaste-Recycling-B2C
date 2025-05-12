package com.sheffield.ewaste.searchdevicevalue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Collections;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class SearchDeviceValueControllerTest {

    @InjectMocks
    private SearchDeviceValueController controller;

    @Mock
    private SearchDeviceValueService searchDeviceValueService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();
    }

    @Test
    @DisplayName("GET /device_suggestion/value/rare returns 200 and JSON list when service finds results")
    void searchDevicesFound() throws Exception {
        // Given
        List<SearchDeviceValueResult> results =
                Collections.singletonList(new SearchDeviceValueResult());
        String expectedKeyword = "iPhone phone smartphone";

        given(searchDeviceValueService.search(expectedKeyword))
                .willReturn(results);

        // When & Then
        mockMvc.perform(get("/device_suggestion/value/rare")
                        .param("deviceName", "iPhone")
                        .param("deviceType", "phone")
                        .param("deviceClassification", "smartphone")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$", hasSize(1)));

        verify(searchDeviceValueService).search(expectedKeyword);
    }

    @Test
    @DisplayName("GET /device_suggestion/value/rare returns 404 when service returns empty list")
    void searchDevicesNotFound() throws Exception {
        // Given
        given(searchDeviceValueService.search("Unknown"))
                .willReturn(Collections.emptyList());

        // When & Then
        mockMvc.perform(get("/device_suggestion/value/rare")
                        .param("deviceName", "Unknown"))
                .andExpect(status().isNotFound());

        verify(searchDeviceValueService).search("Unknown");
    }

    @Test
    @DisplayName("GET /device_suggestion/value/rare returns 404 when service throws exception")
    void searchDevicesError() throws Exception {
        // Given
        given(searchDeviceValueService.search(anyString()))
                .willThrow(new RuntimeException("Search failed"));

        // When & Then
        mockMvc.perform(get("/device_suggestion/value/rare")
                        .param("deviceName", "ErrorCase"))
                .andExpect(status().isNotFound());

        verify(searchDeviceValueService).search("ErrorCase");
    }
}
