package com.studentmanagementsystem.config;

import org.springframework.context.annotation.Bean; 
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.studentmanagementsystem.security.CustomUserDetailsService;
import com.studentmanagementsystem.security.jwtAuthenticationFilter;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
	
	private final jwtAuthenticationFilter  jwtAuthenticationFilter;
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	AuthenticationManager authenticationManager(
			AuthenticationConfiguration configuration) throws Exception{
		return configuration.getAuthenticationManager();
	}
	
	@Bean
	AuthenticationProvider authenticationProvider(
			CustomUserDetailsService userDetailsService,
			PasswordEncoder encoder) {
		
		DaoAuthenticationProvider provider=
				new DaoAuthenticationProvider();
		provider.setUserDetailsService(userDetailsService);
		provider.setPasswordEncoder(encoder);
		return provider;
	}
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity security,
			     AuthenticationProvider provider)throws Exception{
		
		security.authenticationProvider(provider)
	           	 .csrf(csrf->csrf.disable())
		         .sessionManagement(session->
		           session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		         .securityContext(context->
		         context.requireExplicitSave(false))
		         .authorizeHttpRequests(auth->
		         auth.requestMatchers("/api/auth/**",
		        		 "/swagger-ui/**",
		        		 "/swagger-ui.html",
		        		  "/v3/api-docs/**").permitAll()
		         .anyRequest().authenticated())
		         .addFilterBefore(jwtAuthenticationFilter,
		        		 UsernamePasswordAuthenticationFilter.class);
		return security.build();
		         
	}
	@Bean
	public OpenAPI customOpenAPI() {

	    return new OpenAPI()
	            .info(new Info()
	                    .title("Spring Security Demo")
	                    .version("1.0")
	                    .description("Learning Spring Security"))
	            .components(new Components()
	                    .addSecuritySchemes(
	                            "bearer-key",
	                            new SecurityScheme()
	                                    .type(SecurityScheme.Type.HTTP)
	                                    .scheme("bearer")
	                                    .bearerFormat("JWT")
	                    ))
	            .addSecurityItem(
	                    new SecurityRequirement()
	                            .addList("bearer-key")
	            );
	}
}
