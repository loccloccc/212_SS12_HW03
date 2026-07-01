package org.example.bt3.repository;

import org.example.bt3.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * Repository xử lý các thao tác lưu trữ thực thể Account.
 */
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

    Optional<Account> findByAccountId(String accountId);

    Optional<Account> findByAccountNumber(String accountNumber);

    boolean existsByPhone(String phone);

    boolean existsByEmail(String email);

    boolean existsByCitizenId(String citizenId);
}
