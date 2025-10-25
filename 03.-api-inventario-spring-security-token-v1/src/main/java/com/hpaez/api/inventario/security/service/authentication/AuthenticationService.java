package com.hpaez.api.inventario.security.service.authentication;

import com.hpaez.api.inventario.security.dto.LoginRequestDTO;
import com.hpaez.api.inventario.security.dto.LoginResponseDTO;

@FunctionalInterface
public interface AuthenticationService {
	LoginResponseDTO login(LoginRequestDTO loginRequestDTO, Boolean swRefreshToken, String refreshToken) throws AuthenticationServiceException;
}
