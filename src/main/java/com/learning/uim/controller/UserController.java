package com.learning.uim.controller;

import com.learning.uim.dto.UserRequest;
import com.learning.uim.dto.UserResponse;
import com.learning.uim.security.entity.UserInfo;
import com.learning.uim.security.service.UserInfoService;
import com.learning.uim.service.UserAccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/")
public class UserController {

    private final UserAccountService userAccountService;
    private final UserInfoService userInfoService;

    @PostMapping("/account")
    public ResponseEntity<Long> addAccount(@RequestBody UserRequest userRequest) {
        Long accountId = userAccountService.addAccount(userRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(accountId);
    }
    @GetMapping("/accounts")
    public ResponseEntity<List<UserResponse>> getAccounts() {
        List<UserResponse> accounts = userAccountService.getAccounts();
        return ResponseEntity.ok(accounts);
    }
    @PostMapping("/user/register")
    public ResponseEntity<String> registerUser(@RequestBody UserInfo userInfo) {
        userInfoService.registerUser(userInfo);
        return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
    }
}
