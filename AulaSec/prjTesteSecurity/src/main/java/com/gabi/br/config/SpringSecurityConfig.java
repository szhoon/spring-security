package com.gabi.br.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfig {
	
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http
		.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests((requests) -> requests
				
				.requestMatchers( HttpMethod.GET,
						"/funcionarios/**",
						"/setores/**")
						.hasAnyRole("ADMIN", "CONSULTA")
						
				.requestMatchers( HttpMethod.POST,
						"/funcionarios/**",
						"/setores/**")
						.hasRole("ADMIN")
				
				.requestMatchers( HttpMethod.DELETE,
						"/funcionarios/**",
						"/setores/**")
						.hasRole("ADMIN")
						.anyRequest().authenticated()
								
								
						
				)
		.httpBasic(Customizer.withDefaults());
		return http.build();
	}
	
	@Bean
	public InMemoryUserDetailsManager userDetailsService () {
		
		UserDetails admin = User.withDefaultPasswordEncoder()
				.username("admin")
				.password("admin")
				.roles("ADMIN")
				.build();

		UserDetails consulta = User.withDefaultPasswordEncoder()
				.username("consulta")
				.password("12345")
				.roles("CONSULTA")
				.build();
		return new InMemoryUserDetailsManager(admin, consulta);
	}
}
