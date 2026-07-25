package com.giaidev.hg_entertainment_service.configuration;

import java.util.HashSet;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.giaidev.hg_entertainment_service.entity.User;
import com.giaidev.hg_entertainment_service.enums.Role;
import com.giaidev.hg_entertainment_service.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;

@Configuration
@RequiredArgsConstructor // Sẽ tạo 1 constructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Slf4j
public class ApplicationInitConfig {

    PasswordEncoder passwordEncoder;

    @Bean
    @ConditionalOnProperty(
            prefix = "spring",
            value = "datasource.driverClassName",
            havingValue =
                    "com.mysql.cj.jdbc.Driver")
        // Dieu kien co khoi tao Bean khong vi duoi h2 khong giong mysql dang bi
    // loi findByUsername
    // Neu Start test thi sẽ chạy vào h2 bỏ qua Bean applicationRunner Otherwise Start Application thì chạy vào mysql sẽ
    // cho phép Bean Init applicationRunner

    ApplicationRunner applicationRunner(UserRepository userRepository) {
        log.info("Init application.....");
        return args -> {
            if (userRepository.findByUsername("admin").isEmpty()) {
                var roles = new HashSet<String>();
                roles.add(Role.ADMIN.name()); // Có nghĩa là thêm Role.ADMIN vào Set(1 list chứa những item unique)
                User user = User.builder()
                        .username("admin")
                        .password(passwordEncoder.encode("admin"))
                        //                        .roles(roles)
                        .build();

                userRepository.save(user);
                log.warn("admin user has been created with default password: admin, please change it");
            }
        };
    }
}
