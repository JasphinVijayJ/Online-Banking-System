package com.obs.service.implement;

import com.obs.enums.ErrorMessage;
import com.obs.enums.SuccessMessage;
import com.obs.exception.EmailAlreadyExistsException;
import com.obs.exception.EmptyUserRecordsException;
import com.obs.exception.InvalidUserAgeException;
import com.obs.exception.UserNotFoundException;
import com.obs.model.User;
import com.obs.repository.TransactionRepository;
import com.obs.repository.UserRepository;
import com.obs.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class UserServiceImplement implements UserService {

    //	Field Injection
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    @Transactional
    public User registerUser(User user) {
        if (user.getAge() < 18) {
            throw new InvalidUserAgeException(ErrorMessage.INVALID_USER_AGE.getMessage());
        }

        // check if email already exists
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new EmailAlreadyExistsException(ErrorMessage.EMAIL_ALREADY_EXISTS.getMessage());
        }

        // Create Random account number and Check if account number exists
        final Random random = new Random();
        String accountNumber;

        do {
            accountNumber = "OBS" + String.valueOf(random.nextInt(900000) + 100000); // Generate a 6-digit number
        } while (userRepository.existsByAccountNumber(accountNumber));

        user.setAccountNumber(accountNumber);

        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        List<User> users = userRepository.findAll();

        if (users.isEmpty()) {
            throw new EmptyUserRecordsException(ErrorMessage.EMPTY_USER_RECORDS.getMessage());
        }
        return users;
    }

    @Override
    public User getUserByAccountNumber(String accountNumber) {
        return userRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND.getMessage() + accountNumber));
    }

    @Override
    public Double checkBalance(String accountNumber) {
        User user = userRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND.getMessage() + accountNumber));

        return user.getBalance();
    }

    @Override
    @Transactional  // REQUIRED - multiple database operations
    public String deleteUser(String accountNumber) {
        User user = userRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new UserNotFoundException(ErrorMessage.USER_NOT_FOUND.getMessage() + accountNumber));

        transactionRepository.deleteByAccountNumber(accountNumber);
        userRepository.delete(user);
        return SuccessMessage.USER_DELETED.getMessage();
    }
}