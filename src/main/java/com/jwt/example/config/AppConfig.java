package com.jwt.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
//1.simple form level spring security configuration
@Configuration
public class AppConfig {
	
   @Bean
   public UserDetailsService userDetailService() {
	    UserDetails user = User.builder().username("aniket").password(passwordEncoder().encode("test")).roles("ADMIN").build();
	    UserDetails user1 = User.builder().username("omkar").password(passwordEncoder().encode("test")).roles("ADMIN").build();
	    return new InMemoryUserDetailsManager(user, user1);
   }
	
   @Bean
   public PasswordEncoder passwordEncoder(){
	   return new BCryptPasswordEncoder();
   }
   
   @Bean
   public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception {
	   return builder.getAuthenticationManager();
   }
   
	
}
