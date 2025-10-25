package com.hpaez.api.inventario.security.encoder;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.hpaez.api.inventario.security.util.Encrypt;

public class GalaxyPasswordEncoder implements PasswordEncoder{

	private static final PasswordEncoder INSTANCE = new GalaxyPasswordEncoder();
	
	public static PasswordEncoder getInstance() {
		return INSTANCE;
	}
	
	private GalaxyPasswordEncoder() {
		
	}
	
	@Override
	public String encode(CharSequence rawPassword) {
		//return rawPassword.toString();
		return Encrypt.encrypt(rawPassword.toString());
	}

	@Override
	public boolean matches(CharSequence rawPassword, String encodedPassword) {
		//return rawPassword.toString().compareTo(encodedPassword)==0;
		return encode(rawPassword).equals(encodedPassword);
	}

}
