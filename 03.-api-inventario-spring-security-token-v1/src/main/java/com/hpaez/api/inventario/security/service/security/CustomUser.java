package com.hpaez.api.inventario.security.service.security;

import lombok.extern.slf4j.Slf4j;
import java.util.Collection;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import com.hpaez.api.inventario.security.entity.UserEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

@Slf4j
public class CustomUser extends User implements CustomUserDetails{

	private static final long serialVersionUID = -3859505407976259485L;
	private Long id;
	private String fullName;
	private String state;
	private String email;
	private String phone;

	private CustomUser(String username, String password, boolean enabled, boolean accountNonExpired,
			boolean credentialsNonExpired, boolean accountNonLocked,
			Collection<? extends GrantedAuthority> authorities) {
		super(username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);	
	}
	
	private CustomUser(String username, String password, boolean enabled, boolean accountNonExpired,
			boolean credentialsNonExpired, boolean accountNonLocked,
			Collection<? extends GrantedAuthority> authorities, Long id, String fullName, String email, String phone, String state) {
		super(username, password, enabled, accountNonExpired, credentialsNonExpired, accountNonLocked, authorities);
		this.id=id;
		this.fullName=fullName;
		this.email=email;
		this.phone=phone;		
		this.state=state;	
	}
	
	public static CustomUserDetails create(UserEntity userEntity) {
		var authorities=userEntity.getAuthorities().stream().map(a-> new SimpleGrantedAuthority(a.getName().toUpperCase())).toList();
		
		CustomUserDetails customUserDetails=	new CustomUser (
				userEntity.getUserName(),
				userEntity.getPassword(), 
				userEntity.getEnabled(), 
				userEntity.getAccountNonExpired(), 
				userEntity.getCredentialsNonExpired(), 
				userEntity.getAccountNonLocked(), 
				authorities, userEntity.getId(), null,null,null,null
				);	
		log.info("customUserDetails {}",customUserDetails.toString());
		return customUserDetails;
	}



	@Override
	public String getFullName() {
		return fullName;
	}

	@Override
	public String getState() {
		return state;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public String getPhone() {
		return phone;
	}

	@Override
	public Long getId() {
		// TODO Auto-generated method stub
		return id;
	}


}
