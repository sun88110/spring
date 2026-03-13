package com.yedam.app;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder(10);
	}
	
	
	@Bean CustomLoginSuccessHandler successHandler() {
		return new CustomLoginSuccessHandler();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
		.authorizeHttpRequests((requests) -> requests
	            .requestMatchers("/", "/home", "/css/*", "/js/*", "/assets/*").permitAll()
	            .requestMatchers("/admin").hasRole("ADMIN")
	            .anyRequest().authenticated() 
	        ) 
	        .formLogin((form) -> form.successHandler(successHandler()).loginPage("/login").permitAll()
	        )
	        .logout((logout) -> logout
	            .deleteCookies("JSESSIONID")
	            .permitAll()
	        )
	        //.csrf(csrf -> csrf.disable())
	       // .csrf((csrf) -> csrf.ignoringRequestMatchers("/api/*"))
	        ;

	    return http.build();
	}

}