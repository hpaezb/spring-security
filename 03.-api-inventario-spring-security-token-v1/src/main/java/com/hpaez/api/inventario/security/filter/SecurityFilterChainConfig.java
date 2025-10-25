package com.hpaez.api.inventario.security.filter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
public class SecurityFilterChainConfig {

	private final String PUBLIC_MATCHERS[]= {
			"/public/**"
	};
	
	private final String PRIVATE_CONSULTA_MATCHERS[]= {
			"/private/api/v1/productos/consulta/**",
			"/private/api/v1/proveedores/consulta/**"
	};
	
	private final String PRIVATE_GESTION_ADMIN_MATCHERS[]= {
			"/private/api/v1/productos/gestion/admin/**",
			"/private/api/v1/proveedores/gestion/admin/**",
			"/private/api/v1/reportes/gestion/admin/**"
	};
	
	private final String PRIVATE_GESTION_SUPER_MATCHERS[]= {
			"/private/api/v1/productos/gestion/super/**",
			"/private/api/v1/proveedores/gestion/super/**",
			"/private/api/v1/reportes/gestion/super/**"
	};

	private final SecurityTokenFilter securityTokenFilter;
	
	private final SecurityCustomAuthorizationFilter securityCustomAuthorizationFilter;
	
	public SecurityFilterChainConfig(SecurityTokenFilter securityTokenFilter, SecurityCustomAuthorizationFilter securityCustomAuthorizationFilter) {
		this.securityTokenFilter=securityTokenFilter;
		this.securityCustomAuthorizationFilter=securityCustomAuthorizationFilter;
	}
	
    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
    	log.info("defaultSecurityFilterChain...");
        http
        .authorizeHttpRequests((requests) -> requests
        	.requestMatchers(PUBLIC_MATCHERS).permitAll()
            .requestMatchers(PRIVATE_CONSULTA_MATCHERS).hasAnyRole("USER")
            .requestMatchers(PRIVATE_GESTION_ADMIN_MATCHERS).hasAnyRole("ADMIN")
            .requestMatchers(PRIVATE_GESTION_SUPER_MATCHERS).hasAnyRole("SUPER", "GERENTE")
            .anyRequest()
            .authenticated()
        )
        .csrf(AbstractHttpConfigurer::disable);
        http.addFilterBefore(securityTokenFilter, UsernamePasswordAuthenticationFilter.class);
        http.addFilterAfter(securityCustomAuthorizationFilter, SecurityTokenFilter.class);
    return http.build();
    }
    
    @Bean
    AuthenticationProvider authenticationProvider(UserDetailsService userDetailsService, PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
        authenticationProvider.setUserDetailsService(userDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder);
        return authenticationProvider;
    }
      
}
