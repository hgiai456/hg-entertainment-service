package com.giaidev.hg_entertainment_service.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Size;

import com.giaidev.hg_entertainment_service.validator.DobConstraint;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
// Nếu khởi tạo annotation @Data thi tren class thi se tao luon
// => Getter & Setter & Constructor(bắt buộc có attribute)
@NoArgsConstructor // Constructor rỗng
@AllArgsConstructor // Constructor có attribute
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE) // Neu khong khai bao thi private
public class UserCreationRequest {
    @Size(min = 4, message = "USERNAME_INVALID")
    String username;

    @Size(min = 8, message = "PASSWORD_INVALID") // ít nhất 8 ký tự nếu không thì trả ra message lỗi
    String password;

    String firstName;
    String lastName;

    @DobConstraint(min = 16, message = "UNVALID_DOB")
    LocalDate dob;
}
