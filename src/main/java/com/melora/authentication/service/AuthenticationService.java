
package com.melora.authentication.service;

import com.melora.authentication.dto.RegisterRequest;
import com.melora.authentication.dto.RegisterResponse;

public interface AuthenticationService {
    RegisterResponse register(RegisterRequest request);
}
