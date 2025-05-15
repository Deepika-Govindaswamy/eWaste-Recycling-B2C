package com.sheffield.ewaste.submit;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.DeserializationFeature;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import com.sheffield.ewaste.ordermanagement.UnknownOrderDTO;
import com.sheffield.ewaste.ordermanagement.OrderStatus;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class UnknownSubmitControllerTest {

    @InjectMocks
    private UnknownSubmitController controller;

    @Mock
    private UnknownSubmitService unknownSubmitService;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        // Configure ObjectMapper for ISO date-time serialization
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        objectMapper.disable(DeserializationFeature.ADJUST_DATES_TO_CONTEXT_TIME_ZONE);
        MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter(objectMapper);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .setMessageConverters(converter)
                .build();
    }

    @Test
    @DisplayName("POST /api/recycle-orders/unknown/99/confirm returns 200 and correct JSON")
    void confirmUnknownReturnsDto() throws Exception {
        // Arrange: prepare mock DTO
        UnknownOrderDTO dto = new UnknownOrderDTO();
        dto.setId(99L);
        dto.setDeviceClassification("UNKNOWN");
        dto.setDescription("Weird gadget");
        dto.setImageUrls(Arrays.asList("http://img1", "http://img2"));
        dto.setOrderNumber("UN-20250511-042");
        dto.setStatus(OrderStatus.IN_PROGRESS);
        dto.setReplyText(null);
        dto.setCreatedAt(LocalDateTime.of(2025, 5, 11, 11, 0, 0));

        given(unknownSubmitService.submit(eq(99L))).willReturn(dto);

        // Act & Assert
        mockMvc.perform(post("/api/recycle-orders/unknown/99/confirm")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(99))
                .andExpect(jsonPath("$.deviceClassification").value("UNKNOWN"))
                .andExpect(jsonPath("$.description").value("Weird gadget"))
                .andExpect(jsonPath("$.imageUrls[0]").value("http://img1"))
                .andExpect(jsonPath("$.imageUrls[1]").value("http://img2"))
                .andExpect(jsonPath("$.orderNumber").value("UN-20250511-042"))
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"))
                .andExpect(jsonPath("$.replyText").doesNotExist())
                .andExpect(jsonPath("$.createdAt").value("2025-05-11T11:00:00"));

        verify(unknownSubmitService).submit(99L);
    }
}
