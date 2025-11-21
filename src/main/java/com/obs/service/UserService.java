package com.obs.service;

import com.obs.model.User;

import java.util.List;

public interface UserService {

//	Interfaces automatically treat all methods as public abstract, so you don’t need to write public explicitly.

    User registerUser(User user);

    List<User> getAllUsers();

    User getUserByAccountNumber(String accountNumber);

    Double checkBalance(String accountNumber);

    String deleteUser(String accountNumber);
}