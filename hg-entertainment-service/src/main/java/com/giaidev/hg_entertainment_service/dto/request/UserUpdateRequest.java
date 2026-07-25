package com.giaidev.hg_entertainment_service.dto.request;

import java.time.LocalDate;
import java.util.List;

import com.giaidev.hg_entertainment_service.validator.DobConstraint;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    String password;
    String firstName;
    String lastName;

    @DobConstraint(min = 18, message = "UNVALID_DOB") // custom annotation
    LocalDate dob;

    List<String> roles;
}
