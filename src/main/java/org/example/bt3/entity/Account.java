package org.example.bt3.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

/**
 * Thực thể đại diện cho hồ sơ đăng ký tài khoản ngân hàng.
 * Các trường được thiết kế để mở rộng cho các bước eKYC sau này.
 */
@Entity
@Table(name = "accounts", uniqueConstraints = {
        @UniqueConstraint(columnNames = "phone"),
        @UniqueConstraint(columnNames = "email"),
        @UniqueConstraint(columnNames = "citizen_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Account {

    /** Primary key (auto generated) */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Mã tài khoản nội bộ, ví dụ: ACC202300001 */
    @Column(name = "account_id", nullable = false, unique = true, length = 50)
    private String accountId;

    /** Số tài khoản ngân hàng (12 chữ số) */
    @Column(name = "account_number", nullable = false, unique = true, length = 12)
    private String accountNumber;

    /** Họ và tên khách hàng */
    @Column(nullable = false, length = 100)
    private String fullName;

    /** Số điện thoại (10‑11 chữ số) */
    @Column(nullable = false, length = 15)
    private String phone;

    /** Email liên hệ */
    @Column(nullable = false, length = 100)
    private String email;

    /** Số chứng minh nhân dân / CCCD (12 chữ số) */
    @Column(name = "citizen_id", nullable = false, length = 12)
    private String citizenId;

    /** Trạng thái hiện tại của tài khoản */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private AccountStatus status;

    /** Thời gian tạo hồ sơ */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    /** Thời gian cập nhật hồ sơ */
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
}
