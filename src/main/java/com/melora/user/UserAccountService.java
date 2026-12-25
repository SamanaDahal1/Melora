package com.melora.user;

import org.springframework.stereotype.Service;

@Service
public interface UserAccountService {
    UserAccount createUser(String name, String email, String encodedPassword);
    boolean emailExists(String email);
}