package com.learning.uim.repository;

import com.learning.uim.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {



    Optional<UserAccount> findAccountByName(String name);
}
