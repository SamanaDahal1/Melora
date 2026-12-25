
package com.melora.user.service;

import com.melora.user.UserAccount;
import com.melora.user.UserAccountService;
import com.melora.user.entity.Role;
import com.melora.user.entity.User;
import com.melora.user.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class UserAccountServiceImpl implements UserAccountService {
    private final UserRepository userRepository;
    public UserAccountServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    @Transactional
    public UserAccount createUser(String name, String email, String encodedPassword) {
        User user = new User();
        user.setName(name.trim());
        user.setEmail(normalizeEmail(email));
        user.setPassword(encodedPassword);
        user.setRole(Role.USER);
        user.setEnabled(true);
        User savedUser = userRepository.save(user);
        return new UserAccount(savedUser.getId(), savedUser.getName(), savedUser.getEmail(), savedUser.getRole().name());
    }
    @Override
    @Transactional(readOnly = true)
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(normalizeEmail(email));
    }
    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }
}
