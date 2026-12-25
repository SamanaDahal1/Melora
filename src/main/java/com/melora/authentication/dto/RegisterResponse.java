package com.melora.authentication.dto;

import com.melora.user.entity.Role;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class RegisterResponse {
    private UUID id;
    private String name;
    private String email;
    private String role;
}
