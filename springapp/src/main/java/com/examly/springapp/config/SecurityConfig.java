// package com.examly.springapp.config;

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;

// @Configuration
// public class SecurityConfig {

//     @Bean
//     public SecurityFilterChain sfc(HttpSecurity httpSecurity) throws Exception{
//         httpSecurity.csrf().disable().authorizeHttpRequests(auth->auth
//         .requestMatchers("/auth/**")
//         .permitAll()
//         .anyRequest().authenticated())
//         .formLogin();
//         return httpSecurity.build();
//     }
//     @Bean
//     public PasswordEncoder password(){
//         return new BCryptPasswordEncoder();
//     }

// }
