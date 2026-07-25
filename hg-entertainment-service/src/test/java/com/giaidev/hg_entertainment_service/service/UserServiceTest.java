package com.giaidev.hg_entertainment_service.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.TestPropertySource;

import com.giaidev.hg_entertainment_service.dto.request.UserCreationRequest;
import com.giaidev.hg_entertainment_service.dto.response.UserResponse;
import com.giaidev.hg_entertainment_service.entity.User;
import com.giaidev.hg_entertainment_service.exception.AppException;
import com.giaidev.hg_entertainment_service.repository.UserRepository;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
@TestPropertySource("/test.properties")
 class UserServiceTest {
    @Autowired
    private UserService userService;

    @MockitoBean
    private UserRepository userRepository;

    private UserCreationRequest request;
    private UserResponse userResponse;
    private User user;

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

        user = User.builder()
                .id("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10")
                .username("Andrew1")
                .firstName("Giai")
                .lastName("Dam Hoa")
                .dob(dob)
                .build();
    } // Hàm khởi tạo chung

    @Test
    void createUser_validRequest_success() {
        // GIVEN
        when(userRepository.existsByUsername(anyString())).thenReturn(false);
        when(userRepository.save(any())).thenReturn(user);

        // WHEN
        var response = userService.createUser(request);

        // THEN
        Assertions.assertThat(response.getId()).isEqualTo("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10");

        Assertions.assertThat(response.getUsername()).isEqualTo("Andrew1");
    }

    @Test
    void createUser_userExisted_fail() {
        // GIVEN
        when(userRepository.existsByUsername(anyString())).thenReturn(true);

        var exception = assertThrows(AppException.class, () -> userService.createUser(request));

        Assertions.assertThat(exception.getErrorCode().getCode()).isEqualTo(1002);
    }

    @Test
    @WithMockUser(username = "Andrew1")
    void getMyInfo_valid_success() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.of(user));

        var response = userService.getMyInfo();

        Assertions.assertThat(response.getUsername()).isEqualTo("Andrew1");

        Assertions.assertThat(response.getId()).isEqualTo("7acf3b64-acaf-4f2a-aed2-5fcbe86fce10");
    }

    @Test
    @WithMockUser(username = "Andrew1")
    void getMyInfo_userNotFound_error() {
        when(userRepository.findByUsername(anyString())).thenReturn(Optional.ofNullable(null));

        var exception = assertThrows(AppException.class, () -> userService.getMyInfo());

        Assertions.assertThat(exception.getErrorCode().getCode()).isEqualTo(1005);
    }
}

// ./mvnw test jacoco:report
