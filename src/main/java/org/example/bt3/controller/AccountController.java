package org.example.bt3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.bt3.dto.AccountRegisterRequest;
import org.example.bt3.dto.AccountRegisterResponse;
import org.example.bt3.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller tiếp nhận các yêu cầu đăng ký mở tài khoản ngân hàng.
 */
@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    /**
     * API Đăng ký mở tài khoản cơ bản.
     *
     * @param request Payload chứa thông tin đăng ký cơ bản của khách hàng
     * @return DTO chứa mã tài khoản, số tài khoản và trạng thái của tài khoản
     */
    @PostMapping("/register")
    public ResponseEntity<AccountRegisterResponse> registerAccount(@Valid @RequestBody AccountRegisterRequest request) {
        AccountRegisterResponse response = accountService.registerAccount(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
