package com.learning.uim.service;

import com.learning.uim.dto.UserRequest;
import com.learning.uim.dto.UserResponse;
import com.learning.uim.entity.UserAccount;
import com.learning.uim.exception.UserNotFoundException;
import com.learning.uim.repository.UserAccountRepository;
import com.learning.uim.transformer.UserAccountTransformer;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor

public class UserAccountServiceImpl implements UserAccountService {

    private final UserAccountRepository userAccountRepository;

    @Override
    public Long addAccount(UserRequest userRequest) {
        UserAccount userAccount = UserAccountTransformer.toUserAccount(userRequest);
        UserAccount savedAccount = userAccountRepository.save(userAccount);
        return savedAccount.getId();
    }

    @Override
    public UserResponse getAccount(Long id) {
        UserAccount userAccount = userAccountRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        return UserAccountTransformer.toUserResponse(userAccount);
    }

    @Override
    public UserResponse getAccount(String name) {
        return null;
    }

    @Override
    public List<UserResponse> getAccounts() {
        List<UserAccount> userAccountList = userAccountRepository.findAll();
        return userAccountList.stream().map(UserAccountTransformer::toUserResponse).toList();
    }
}
