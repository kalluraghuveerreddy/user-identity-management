package com.learning.uim.transformer;

import com.learning.uim.dto.UserRequest;
import com.learning.uim.dto.UserResponse;
import com.learning.uim.entity.UserAccount;

public class UserAccountTransformer {

    public static UserAccount toUserAccount(UserRequest userRequest) {
        UserAccount userAccount = new UserAccount();
        userAccount.setName(userRequest.name());
        userAccount.setEmail(userRequest.email());
        userAccount.setAge(userRequest.age());
        userAccount.setLocation(userRequest.location());
        return userAccount;
    }

    public static UserResponse toUserResponse(UserAccount userAccount) {
        return new UserResponse(
                userAccount.getId(),
                userAccount.getName(),
                userAccount.getEmail(),
                userAccount.getAge(),
                userAccount.getLocation()
        );
    }
}
