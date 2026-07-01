package org.example.bt3.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bt3.dto.AccountRegisterRequest;
import org.example.bt3.dto.AccountRegisterResponse;
import org.example.bt3.entity.Account;
import org.example.bt3.entity.AccountStatus;
import org.example.bt3.exception.DuplicateResourceException;
import org.example.bt3.repository.AccountRepository;
import org.example.bt3.service.AccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Random;

/**
 * Service implementation xử lý nghiệp vụ đăng ký tài khoản eKYC.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final Random random = new Random();

    @Override
    @Transactional
    public AccountRegisterResponse registerAccount(AccountRegisterRequest request) {
        log.info("Bắt đầu xử lý đăng ký mở tài khoản cho số điện thoại: {}", request.getPhone());

        // 1. Kiểm tra tính duy nhất (Unique constraints)
        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new DuplicateResourceException("Số điện thoại đã tồn tại trên hệ thống.");
        }
        if (accountRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email đã tồn tại trên hệ thống.");
        }
        if (accountRepository.existsByCitizenId(request.getCitizenId())) {
            throw new DuplicateResourceException("Số CCCD đã tồn tại trên hệ thống.");
        }

        // 2. Sinh mã tài khoản nội bộ (accountId) duy nhất
        String accountId = generateUniqueAccountId();

        // 3. Sinh số tài khoản ngân hàng (accountNumber) gồm 12 chữ số duy nhất
        String accountNumber = generateUniqueAccountNumber();

        // 4. Tạo thực thể Account và lưu vào DB
        Account account = Account.builder()
                .accountId(accountId)
                .accountNumber(accountNumber)
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .status(AccountStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        Account savedAccount = accountRepository.save(account);
        log.info("Đăng ký tài khoản thành công. AccountId: {}, AccountNumber: {}", 
                savedAccount.getAccountId(), savedAccount.getAccountNumber());

        // 5. Trả về kết quả
        return AccountRegisterResponse.builder()
                .accountId(savedAccount.getAccountId())
                .accountNumber(savedAccount.getAccountNumber())
                .status(savedAccount.getStatus().name())
                .build();
    }

    /**
     * Sinh mã tài khoản nội bộ (accountId) định dạng ACC + timestamp + 3 số ngẫu nhiên.
     */
    private String generateUniqueAccountId() {
        String accountId;
        int retries = 0;
        do {
            long timestamp = System.currentTimeMillis();
            int randVal = random.nextInt(900) + 100; // 3 chữ số ngẫu nhiên
            accountId = "ACC" + timestamp + randVal;
            retries++;
            if (retries > 10) {
                throw new RuntimeException("Không thể sinh mã tài khoản nội bộ.");
            }
        } while (accountRepository.findByAccountId(accountId).isPresent());
        return accountId;
    }

    /**
     * Sinh số tài khoản gồm 12 chữ số ngẫu nhiên và đảm bảo duy nhất.
     */
    private String generateUniqueAccountNumber() {
        String accountNumber;
        int retries = 0;
        do {
            // Tạo số tài khoản 12 chữ số ngẫu nhiên (bắt đầu bằng số khác 0)
            long min = 100_000_000_000L;
            long max = 999_999_999_999L;
            long range = max - min + 1;
            long randomValue = min + (long)(random.nextDouble() * range);
            accountNumber = String.valueOf(randomValue);
            retries++;
            if (retries > 10) {
                throw new RuntimeException("Không thể sinh số tài khoản ngân hàng.");
            }
        } while (accountRepository.findByAccountNumber(accountNumber).isPresent());
        return accountNumber;
    }
}
