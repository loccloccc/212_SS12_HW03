package org.example.bt3.entity;

/**
 * Trạng thái của tài khoản trong hệ thống.
 */
public enum AccountStatus {
    /** Chờ phê duyệt/xác minh eKYC */
    PENDING,
    /** Đang hoạt động */
    ACTIVE,
    /** Đang bị khóa tạm thời */
    LOCKED
}
