package com.hpaez.api.inventario.security.apps;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;

public class AppPasswordEncoder {

	public static void main(String[] args) {
		BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
		System.out.println(bCryptPasswordEncoder.encode("789"));
		
//		PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//		System.out.println(passwordEncoder.encode("adminpass"));
//		
//		PasswordEncoder passwordEncoder2 = new BCryptPasswordEncoder(10);
//		String psw = passwordEncoder2.encode("password");
//		System.out.println(psw);

		Argon2PasswordEncoder encoder = Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
		
		Argon2PasswordEncoder argon2PasswordEncoder= new Argon2PasswordEncoder( 16, // saltLength (bytes)
	            32, // hashLength (bytes)
	            1,  // parallelism (CPU cost)
	            1 << 14, // memoryCost (KB, 16384KB = 16MB)
	            2   // iterations (time cost)
	            );
		
		System.out.println(argon2PasswordEncoder.encode("456"));
		
	}
}
