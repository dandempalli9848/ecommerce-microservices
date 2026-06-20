package com.ecommerce.auth_service.RequestDTo;

import lombok.Data;

@Data
public class LoginRequest {

    private String username;

    private String password;

}
