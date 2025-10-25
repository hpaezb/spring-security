package com.hpaez.api.inventario.security.filter;

import java.io.IOException;
import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RequiredArgsConstructor
@Slf4j
@Component
public class SecurityCustomAuthorizationFilter extends OncePerRequestFilter {

	@Value("${custom.security.horario.termino}")
	private Integer horarioTermino;
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		log.info("SecurityCustomAuthorizationFilter...");
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        if (auth != null && auth.isAuthenticated()) {

            //String username = auth.getName();
            //String uri = request.getRequestURI();

            //boolean autorizado = businessValidationService.validarAcceso(username, uri);

			log.info("Hour => {}", LocalDateTime.now().getHour());
			log.info("horarioTermino => {}", horarioTermino);
			
			if (LocalDateTime.now().getHour()>=horarioTermino) {
                response.setStatus(HttpServletResponse.SC_FORBIDDEN);
                response.getWriter().write("ACCESO DENEGADO: Política de negocio no cumplida.");
                return;
            }
        }

        filterChain.doFilter(request, response);
		
	}

}
