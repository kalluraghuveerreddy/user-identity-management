package com.learning.uim.service;

import com.learning.uim.dto.UserRequest;
import com.learning.uim.dto.UserResponse;

import java.util.List;

public interface UserAccountService {
    Long addAccount(UserRequest userRequest);

    UserResponse getAccount(Long id);

    UserResponse getAccount(String name);

    List<UserResponse> getAccounts();

    void deleteAccount(Long id);
}
