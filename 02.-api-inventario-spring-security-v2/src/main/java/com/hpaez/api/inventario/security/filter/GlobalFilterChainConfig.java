package com.hpaez.api.inventario.security.filter;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import lombok.extern.slf4j.Slf4j;
import static org.springframework.security.config.Customizer.withDefaults;
import javax.sql.DataSource;

@EnableMethodSecurity
@Slf4j
@Configuration
public class GlobalFilterChainConfig {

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

	private final String SQL_USER = """
			select user_name as username, password, state as enabled from
	seg_user where user_name= ? """;

	private final String SQL_AUTHORITIES = """
			select usu.user_name as username, upper(aut.name) as authority from
	seg_authority aut inner join seg_user_authority usa on
	aut.authority_id=usa.authority_id inner join seg_user usu on
	usa.user_id= usu.user_id and usu.user_name= ? """;

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http, JdbcUserDetailsManager userDetailsManager) throws Exception {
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
        .csrf(AbstractHttpConfigurer::disable)
        .userDetailsService(userDetailsManager)
        .httpBasic(withDefaults());
        
        return http.build();
    }
    
	@Bean
	JdbcUserDetailsManager jdbcUserDetailsManager(@Qualifier("securityDataSource") DataSource ds) throws Exception {
		log.info("SQL_USER {}", SQL_USER);
		log.info("SQL_AUTHORITIES {}", SQL_AUTHORITIES);
		JdbcUserDetailsManager manager = new JdbcUserDetailsManager(ds);
		manager.setUsersByUsernameQuery(SQL_USER);
		manager.setAuthoritiesByUsernameQuery(SQL_AUTHORITIES);
		
		return manager;
	}      
}
