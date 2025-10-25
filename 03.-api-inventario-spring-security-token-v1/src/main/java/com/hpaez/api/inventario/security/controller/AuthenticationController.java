package com.hpaez.api.inventario.security.controller;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.hpaez.api.inventario.security.dto.LoginRequestDTO;
import com.hpaez.api.inventario.security.dto.LoginResponseDTO;
import com.hpaez.api.inventario.security.service.authentication.AuthenticationService;
import com.hpaez.api.inventario.security.service.authentication.AuthenticationServiceException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import java.util.HashMap;
import java.util.Map;
import static com.hpaez.api.inventario.security.constants.SecurityTokenConstant.*;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping(API_AUTH)
public class AuthenticationController {

	private final AuthenticationService authenticationService;
	
	@PostMapping(LOGIN_URL)
	public ResponseEntity<?> signinHeader(HttpServletResponse response, @RequestBody LoginRequestDTO request) {
		log.info("login ...");
		
		try {		
			LoginResponseDTO  loginResponseDTO = authenticationService.login(request, true, null);
			log.info("token {}", loginResponseDTO.token());
			
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("token", TOKEN_BEARER_PREFIX + loginResponseDTO.token());
			responseHeaders.set("RefreshToken", TOKEN_BEARER_PREFIX + loginResponseDTO.refreshToken());
			
			return ResponseEntity.ok().headers(responseHeaders).build();
			
		} catch (AuthenticationServiceException e) {
			e.printStackTrace();
			Map<String, String> body = new HashMap<>();
			body.put("error", "Error interno");
			return ResponseEntity.internalServerError().body(body);
		}
	}
	
	@PostMapping(LOGIN_BODY_URL)
	public ResponseEntity<?> signinBody(HttpServletResponse response, @RequestBody LoginRequestDTO request) {
		log.info("login ...");
		
		try {
			LoginResponseDTO  loginResponseDTO = authenticationService.login(request, true, null);
			log.info("token {}", loginResponseDTO.token());
			
			Map<String, String> body = new HashMap<>();
			body.put("type", TOKEN_BEARER_PREFIX);
			body.put("token",loginResponseDTO.token());
			body.put("refreshToken",loginResponseDTO.refreshToken());
			return ResponseEntity.ok().body(body);
			
		} catch (AuthenticationServiceException e) {
			e.printStackTrace();
			Map<String, String> body = new HashMap<>();
			body.put("error", "Error interno");
			return ResponseEntity.internalServerError().body(body);
		}
	}
	
	@PostMapping(TOKEN_REFRESH_URL)
	public ResponseEntity<?> refreshToken(HttpServletResponse response, @RequestParam("refreshToken") String refreshToken) {
		log.info("login ...");
		
		try {
			LoginResponseDTO  loginResponseDTO = authenticationService.login(null, false, refreshToken);
			log.info("Nuevo Token {}", loginResponseDTO.token());	

			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("token", TOKEN_BEARER_PREFIX + loginResponseDTO.token());
		
			return ResponseEntity.ok().headers(responseHeaders).build();
			
		} catch (AuthenticationServiceException e) {
			e.printStackTrace();
			Map<String, String> body = new HashMap<>();
			body.put("error", "Error interno");
			return ResponseEntity.internalServerError().body(body);
		}
	}		
}
