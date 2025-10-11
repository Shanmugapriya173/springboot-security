package com.demo.myapp.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .authorizeHttpRequests(auth -> auth
                                                .requestMatchers("/", "/h2-console/**").permitAll()
                                                .requestMatchers("/user").hasRole("USER")
                                                .requestMatchers("/admin").hasRole("ADMIN")
                                                .anyRequest().authenticated())
                                .formLogin(login -> {
                                })
                                .logout(logout -> {
                                })
                        .csrf(AbstractHttpConfigurer::disable) // needed for H2 console access
                        .headers(headers -> headers
                                .frameOptions(HeadersConfigurer.FrameOptionsConfig::disable)); // for H2 console frames;
                return http.build();
        }

        @Bean
        public UserDetailsService userDetailsService(DataSource datasource) {
                return new JdbcUserDetailsManager(datasource);
        }
}
