package com.learning.uim.controller;

import com.learning.uim.dto.UserRequest;
import com.learning.uim.dto.UserResponse;
import com.learning.uim.service.UserAccountService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    private final UserAccountService userAccountService;

    @Value("${build.version}")
    private String buildVersion;

    @Autowired
    private Environment environment;

    public UserController(UserAccountService userAccountService) {
        this.userAccountService = userAccountService;
    }

    @PostMapping("/register")
    public ResponseEntity<Long> addAccount(@RequestBody UserRequest userRequest) {
        Long accountId = userAccountService.addAccount(userRequest);
        logger.info("Account ID: {}", accountId);
        return ResponseEntity.status(HttpStatus.CREATED).body(accountId);
    }
    @GetMapping("/fetch")
    public ResponseEntity<List<UserResponse>> getAccounts() {
        List<UserResponse> accounts = userAccountService.getAccounts();
        logger.debug("Account list: {}", accounts);
        return ResponseEntity.ok(accounts);
    }
    /*
    * ERROR
    * WARN
    * INFO
    * DEBUG
    * TRACE
    * */
    @GetMapping("/fetch/{id}")
    public ResponseEntity<UserResponse> getAccount(@PathVariable Long id) {
        UserResponse account = userAccountService.getAccount(id);
        return ResponseEntity.ok(account);
    }

    @GetMapping("/fetchByName/{name}")
    public ResponseEntity<UserResponse> getAccount(@PathVariable String name) {
        UserResponse account = userAccountService.getAccount(name);
        return ResponseEntity.ok(account);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteAccount(@PathVariable Long id) {
        userAccountService.deleteAccount(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/build-version")
    public ResponseEntity<String> getBuildVersion() {
        return ResponseEntity.ok(buildVersion);
    }

    @GetMapping("/java-version")
    public ResponseEntity<String> getJavaVersion() {
        return ResponseEntity.ok(environment.getProperty("JAVA_HOME"));
    }


}