package com.giaidev.hg_entertainment_service.controller;

import java.time.LocalDate;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;


import com.giaidev.hg_entertainment_service.dto.request.UserCreationRequest;
import com.giaidev.hg_entertainment_service.dto.response.UserResponse;
import com.giaidev.hg_entertainment_service.service.UserService;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;


@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
@TestPropertySource("/test.properties")
class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserService userService;

    private UserCreationRequest request;
    private UserResponse userResponse;

    private LocalDate dob;

    @BeforeEach
    void initData() {
        dob = LocalDate.of(2004, 12, 30);

        request = UserCreationRequest.builder() // Create a request
                .username("Andrew1")
                .firstName("Giai")
                .lastName("Dam Hoa")
                .password("12345678")
                .dob(dob)
                .build();

        userResponse = UserResponse.builder() // Create a response
                .id("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10")
                .username("Andrew1")
                .firstName("Giai")
                .lastName("Dam Hoa")
                .dob(dob)
                .build();
    } // Hàm khởi tạo chung

    @Test
    void createUser_validRequest_success() throws Exception {
        // The Unit Test is included 3 parts:
        // GIVEN: Dự đoán được xảy ra như vây là request và response đã tạo sẵn
        // Mock được createUser - Service và test này không chạy vào service
        ObjectMapper objectMapper = JsonMapper.builder().build();
        String content = objectMapper.writeValueAsString(request);

        Mockito.when(userService.createUser(ArgumentMatchers.any())).thenReturn(userResponse);

        // WHEN,THEN:
        mockMvc.perform(MockMvcRequestBuilders.post("/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE) // Data Type is JSON
                        .content(content)) // content = body trong request
                .andExpect(MockMvcResultMatchers.status().isOk()) // Mong đợi là status = 400
                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1000)) // code = 1000
                .andExpect(MockMvcResultMatchers.jsonPath("result.id")
                        .value("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10")); // perform is request creation
    }

    @Test
    void createUser_usernameInvalid_fail() throws Exception {

        request.setUsername("Lam");
        ObjectMapper objectMapper = JsonMapper.builder().build();

        String content = objectMapper.writeValueAsString(request);

        // WHEN,THEN:
        mockMvc.perform(MockMvcRequestBuilders.post("/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE) // Data Type is JSON
                        .content(content)) // content = body trong request
                .andExpect(MockMvcResultMatchers.status().isBadRequest()) // Mong đợi là status = 200
                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1003)) // code = 1000
                .andExpect(MockMvcResultMatchers.jsonPath("message")
                        .value("Username must be at least 4 characters")); // perform is request creation
    }
}
