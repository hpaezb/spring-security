package com.hpaez.api.inventario.security.service.security;

import org.springframework.security.core.userdetails.UserDetails;

public interface CustomUserDetails extends UserDetails {
	Long getId();	
	String getFullName();
	String getEmail();
	String getPhone();
	String getState();
}
