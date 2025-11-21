package com.obs.controller;

import com.obs.model.User;
import com.obs.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/obs/users")
public class UserController {

    //	Since your UserController class has only one constructor, you can omit @Autowired
    private final UserService userService;

    //	Constructor Injection
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public User registerUser(@Valid @RequestBody User user) {
        return userService.registerUser(user);
    }

    @GetMapping("/allUsers")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{accountNumber}")
    public User getUserByAccountNumber(@PathVariable String accountNumber) {
        return userService.getUserByAccountNumber(accountNumber);
    }

    @GetMapping("/balance/{accountNumber}")
    public Double checkBalance(@PathVariable String accountNumber) {
        return userService.checkBalance(accountNumber);
    }

    @DeleteMapping("/{accountNumber}")
    public String deleteUser(@PathVariable String accountNumber) {
        return userService.deleteUser(accountNumber);
    }
}