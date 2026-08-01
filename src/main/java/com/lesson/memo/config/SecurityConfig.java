package com.lesson.memo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.lesson.memo.security.AdminDetailService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http, AdminDetailService adminDetailService)throws Exception{
		http.userDetailsService(adminDetailService)
		
		.authorizeHttpRequests(auth -> auth.requestMatchers(
				"/admin/signup",
				"/admin/signin",
				"/css/**",
				"/js/**",
				"/images/**").permitAll().anyRequest().authenticated())
		    
		.formLogin(login -> login
		    		.loginPage("/admin/signin")
		    		.loginProcessingUrl("/admin/signin")
		    		.usernameParameter("email")
		    		.defaultSuccessUrl("/memo", true)
		    		.permitAll())
		
		.logout(logout -> logout
				.logoutUrl("/logout")
				.logoutSuccessUrl("/admin/signin")
				.permitAll());
		return http.build();
	}
	

}
