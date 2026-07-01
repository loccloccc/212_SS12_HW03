package org.example.bt3.dto;

import lombok.*;
import java.io.Serializable;

/**
 * DTO phản hồi sau khi đăng ký tài khoản thành công.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccountRegisterResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Mã tài khoản nội bộ */
    private String accountId;

    /** Số tài khoản ngân hàng */
    private String accountNumber;

    /** Trạng thái tài khoản ban đầu (PENDING) */
    private String status;
}
