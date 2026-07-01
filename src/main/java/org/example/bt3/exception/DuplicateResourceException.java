package org.example.bt3.exception;

/**
 * Ngoại lệ ném ra khi có trường dữ liệu duy nhất bị trùng lặp (ví dụ: Số điện thoại, Email, CCCD).
 */
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
