package com.hpaez.api.inventario.security.token;

import org.springframework.security.core.userdetails.UserDetails;
import com.hpaez.api.inventario.security.dto.LoginResponseDTO;
import com.hpaez.api.inventario.security.service.security.CustomUserDetails;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;

public interface JWTService {

	LoginResponseDTO generateJwtToken(CustomUserDetails userDetails, Boolean swRefreshToken, String refreshToken);
	String  getUserNameFromJwtToken(String token);
	Claims getAllClaims(String token);
	boolean validateJwtToken(String token);
	String getJwtToken(HttpServletRequest request);
}
