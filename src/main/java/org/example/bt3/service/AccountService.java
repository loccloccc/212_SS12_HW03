package org.example.bt3.service;

import org.example.bt3.dto.AccountRegisterRequest;
import org.example.bt3.dto.AccountRegisterResponse;

/**
 * Service xử lý nghiệp vụ đăng ký tài khoản.
 */
public interface AccountService {

    /**
     * Đăng ký mở tài khoản ngân hàng cơ bản.
     *
     * @param request thông tin đăng ký của khách hàng
     * @return thông tin tài khoản được sinh ra sau khi đăng ký
     */
    AccountRegisterResponse registerAccount(AccountRegisterRequest request);
}
