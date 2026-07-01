package org.example.bt3.dto;

import org.example.bt3.validation.ValidCitizenId;
import jakarta.validation.constraints.*;
import lombok.*;
import java.io.Serializable;

/**
 * DTO yêu cầu đăng ký mở tài khoản.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegisterRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotBlank(message = "Họ và tên không được để trống")
    @Size(min = 2, max = 100, message = "Họ và tên phải từ 2 đến 100 ký tự")
    private String fullName;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^\\d{10,11}$", message = "Số điện thoại phải có từ 10 đến 11 chữ số")
    private String phone;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Địa chỉ email không hợp lệ")
    @Size(max = 100, message = "Email không được dài quá 100 ký tự")
    private String email;

    @NotBlank(message = "Số CCCD không được để trống")
    @ValidCitizenId
    private String citizenId;
}
