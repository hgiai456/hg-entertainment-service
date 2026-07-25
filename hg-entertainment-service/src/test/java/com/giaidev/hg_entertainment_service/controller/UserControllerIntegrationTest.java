//package com.giaidev.identity_service.controller;
//
//import java.time.LocalDate;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.test.context.DynamicPropertyRegistry;
//import org.springframework.test.context.DynamicPropertySource;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
//import org.testcontainers.containers.MySQLContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
//import com.giaidev.identity_service.dto.request.UserCreationRequest;
//import com.giaidev.identity_service.dto.response.UserResponse;
//
//import lombok.extern.slf4j.Slf4j;
//
//@Slf4j
//@SpringBootTest
//@AutoConfigureMockMvc
//@Testcontainers
//public class UserControllerIntegrationTest {
//    @Container
//    static final MySQLContainer<?> MY_SQL_CONTAINER = new MySQLContainer<>("mysql:8.0.36");
//
//    @DynamicPropertySource
//    static void configureDatasource(DynamicPropertyRegistry registry) {
//
//        registry.add("spring.datasource.url", MY_SQL_CONTAINER::getJdbcUrl);
//
//        registry.add("spring.datasource.username", MY_SQL_CONTAINER::getUsername);
//
//        registry.add("spring.datasource.password", MY_SQL_CONTAINER::getPassword);
//
//        registry.add("spring.datasource.driver-class-name", () -> "com.mysql.cj.jdbc.Driver");
//
//        registry.add("spring.jpa.hibernate.ddl-auto", () -> "update");
//
//        registry.add("spring.jpa.properties.hibernate.dialect", () -> "org.hibernate.dialect.MySQLDialect");
//
//        log.info("MYSQL URL: {}", MY_SQL_CONTAINER.getJdbcUrl());
//    }
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    private UserCreationRequest request;
//    private UserResponse userResponse;
//    private LocalDate dob;
//
//    @BeforeEach
//    void initData() {
//        dob = LocalDate.of(2004, 12, 30);
//
//        request = UserCreationRequest.builder() // Create a request
//                .username("Andrew1")
//                .firstName("Giai")
//                .lastName("Dam Hoa")
//                .password("12345678")
//                .dob(dob)
//                .build();
//
//        userResponse = UserResponse.builder() // Create a response
//                .id("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10")
//                .username("Andrew1")
//                .firstName("Giai")
//                .lastName("Dam Hoa")
//                .dob(dob)
//                .build();
//    } // Hàm khởi tạo chung
//
//    @Test
//    void createUser_validRequest_success() throws Exception {
//        ObjectMapper objectMapper = new ObjectMapper();
//
//        objectMapper.registerModule(new JavaTimeModule());
//
//        String content = objectMapper.writeValueAsString(request);
//
//        // WHEN,THEN:
//        var response = mockMvc.perform(MockMvcRequestBuilders.post("/users")
//                        .contentType(MediaType.APPLICATION_JSON_VALUE) // Data Type is JSON
//                        .content(content)) // content = body trong request
//                .andExpect(MockMvcResultMatchers.status().isOk()) // Mong đợi là status = 400
//                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1000)) // code = 1000
//                .andExpect(MockMvcResultMatchers.jsonPath("result.username").value("Andrew1"))
//                .andExpect(MockMvcResultMatchers.jsonPath("result.firstName").value("Giai"))
//                .andExpect(MockMvcResultMatchers.jsonPath("result.lastName").value("Dam Hoa"));
//
//        // perform is request creation
//        log.info("Result: {}", response.andReturn().getResponse().getContentAsString());
//    }
//}
