package com.hpaez.api.inventario.security.config;

import java.util.HashMap;
import java.util.Map;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.DelegatingPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.hpaez.api.inventario.security.encoder.GalaxyPasswordEncoder;

@Configuration
public class PasswordEncoderConfig {

	private final Integer STRENGTH=10;

	@Bean
	PasswordEncoder passwordEncoder() {
		String id="bcrypt";
		
		Map<String, PasswordEncoder> encoders = new HashMap<>();
		
		encoders.put("gtcrypt", GalaxyPasswordEncoder.getInstance());
		encoders.put("bcrypt", new BCryptPasswordEncoder(STRENGTH));
		encoders.put("argon2", new Argon2PasswordEncoder(16,32,1, 1 << 14, 2));
		
        DelegatingPasswordEncoder delegatingPasswordEncoder =
                new DelegatingPasswordEncoder(id, encoders);

        delegatingPasswordEncoder.setDefaultPasswordEncoderForMatches(new BCryptPasswordEncoder());

        return delegatingPasswordEncoder;		
	}	
}
