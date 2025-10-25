package com.hpaez.api.inventario.security.service.authentication;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import com.hpaez.api.inventario.security.dto.LoginRequestDTO;
import com.hpaez.api.inventario.security.dto.LoginResponseDTO;
import com.hpaez.api.inventario.security.service.security.CustomUserDetails;
import com.hpaez.api.inventario.security.token.JWTService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import static java.util.Objects.isNull;

@Slf4j
@RequiredArgsConstructor
@Service
public class AuthenticacionServiceImpl implements AuthenticationService {

	private final AuthenticationManager authenticationManager;
	private final UserDetailsService userDetailsService;
	private final JWTService jWTService;

	@Override
	public LoginResponseDTO login(LoginRequestDTO loginRequestDTO, Boolean swRefreshToken, String refreshToken) throws AuthenticationServiceException {
		
		try {
			log.info("loginRequestDTO {}",loginRequestDTO);

			String userName;
			
			if(isNull(loginRequestDTO)) {
				userName = jWTService.getUserNameFromJwtToken(refreshToken);
			}else {
				userName = loginRequestDTO.userName();
			}
			CustomUserDetails userDetails= (CustomUserDetails) userDetailsService.loadUserByUsername(userName);
			
			log.info("UserDetails {}",userDetails);
			
			if (isNull(userDetails)) {
				throw new AuthenticationServiceException("Invalid user or password.");
			}

			if(!isNull(loginRequestDTO)) {
				authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequestDTO.userName(), loginRequestDTO.password()));
			}
			LoginResponseDTO loginResponseDTO = jWTService.generateJwtToken(userDetails, swRefreshToken, refreshToken);
			
			return loginResponseDTO;
		} catch (Exception e) {
			throw e;
		}
		
	}

}
