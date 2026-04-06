package com.task.aoptask2.config;

import com.task.aoptask2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();  // for testing only
    }


    @Autowired
    private UserService userService;

//    @Bean
//    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//        http
//                .csrf(csrf -> csrf.disable())
//                .authorizeHttpRequests(auth -> auth
//                        .requestMatchers("/register/**").permitAll()
//                        .anyRequest().authenticated()
//                );
//
//        return http.build();
//    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth->
                        auth
                                .requestMatchers("/register/**").permitAll()
                                .requestMatchers("/application").permitAll()
//                                .requestMatchers("/admin/**").permitAll()
//                                .requestMatchers("/customer/**").permitAll()
//                                .requestMatchers("/administrator/**").permitAll()
//                                .requestMatchers("/officer/**").permitAll()
                                .anyRequest().authenticated())
                .userDetailsService(userService)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
