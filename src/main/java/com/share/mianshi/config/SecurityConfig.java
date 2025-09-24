package com.share.mianshi.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collections;

/**
 * @author LT
 * @date 2025/9/24 - 0:28
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login").permitAll() //允许所有人访问
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form //表单登录
                        .loginProcessingUrl("/login") //指定/login为登录处理断点
                        .defaultSuccessUrl("/hello", true) //登录成功定义到/hello
                        .permitAll()
                )
                .logout(logout -> logout.permitAll());
        return http.build();
    }

    @Value("${spring.security.user.name}")
    private String username;

    @Value("${spring.security.user.password}")
    private String password;

    @Bean
    public UserDetailsService userDetailsService() {
        InMemoryUserDetailsManager inMemoryUserDetailsManager = new InMemoryUserDetailsManager();
        inMemoryUserDetailsManager.createUser(
                User.withUsername(username)
                        .password("{noop}"+password)
                        .roles("USER")
                        .build()
        );
        return inMemoryUserDetailsManager;
//        UserDetails user = User.withUsername(username)
//                .password("{noop}"+password)
//                .roles("USER")
//                .build();
//        return new InMemoryUserDetailsManager(Collections.singleton(user));
    }
}
