package com.hpaez.api.inventario.security.service.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.hpaez.api.inventario.security.entity.UserEntity;
import com.hpaez.api.inventario.security.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UserDetailsServiceImpl implements UserDetailsService{

	private final UserRepository userRepository;
	
	public UserDetailsServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	/*
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity userEntity= userRepository.loadUserByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException(String.format("User not found => %s",username)));
		
		UserDetails user=User
				.builder()
				.username(userEntity.getUserName())
				.password(userEntity.getPassword())
				.authorities(userEntity.getAuthorities().stream().map(a-> new SimpleGrantedAuthority(a.getName().toUpperCase())).toList())
				.build();
		log.info(user.toString());
		return user;
	}
	*/
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		UserEntity userEntity= userRepository.loadUserByUsername(username)
				.orElseThrow(()-> new UsernameNotFoundException(String.format("User not found => %s",username)));
		log.info("userEntity {}",userEntity.toString());
		return CustomUser.create(userEntity); 
	}	
}
