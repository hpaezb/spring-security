package com.hpaez.api.inventario.security.provider;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import static java.util.Objects.isNull;
import java.time.LocalDateTime;
import lombok.extern.slf4j.Slf4j;
import com.hpaez.api.inventario.security.exceptions.SecurityAuthenticationException;
import static com.hpaez.api.inventario.security.constants.SecurityConstant.MSG_CREDENTIALS_ERROR;

@Slf4j
@Component
public class CustomAuthenticationProvider implements AuthenticationProvider {

	private final UserDetailsService userDetailsService;
	private final PasswordEncoder passwordEncoder;
	
	@Value("${custom.security.horario.termino}")
	private Integer horarioTermino;

	public CustomAuthenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
		this.userDetailsService = userDetailsService;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public Authentication authenticate(Authentication authentication) throws AuthenticationException {

		try {
			String userName = authentication.getName();
			String password = authentication.getCredentials().toString();
			String principal = authentication.getPrincipal().toString();

			log.info("userName => {}", userName);
			log.info("password => {}", password);
			log.info("principal => {}", principal);

			UserDetails userDetails = userDetailsService.loadUserByUsername(userName);

			if (isNull(userDetails)) {
				throw new BadCredentialsException(MSG_CREDENTIALS_ERROR);
			}
			
			if (userDetails.getUsername().equals(userName) && passwordEncoder.matches(password,userDetails.getPassword())) {		
				// Verifico horario
				log.info("Hour => {}", LocalDateTime.now().getHour());
				log.info("horarioTermino => {}", horarioTermino);
				
				if (LocalDateTime.now().getHour()>=horarioTermino) {
					throw new SecurityAuthenticationException("Horario no válido");
				}
				
				UsernamePasswordAuthenticationToken upat = new UsernamePasswordAuthenticationToken(userName, password,userDetails.getAuthorities());
				return upat;
			}
			throw new BadCredentialsException(MSG_CREDENTIALS_ERROR);
		} catch (Exception e) {
			e.printStackTrace();
			throw new BadCredentialsException(MSG_CREDENTIALS_ERROR);
		}
	}

	@Override
	public boolean supports(Class<?> authentication) {
		return authentication.equals(UsernamePasswordAuthenticationToken.class);	
	}
}
