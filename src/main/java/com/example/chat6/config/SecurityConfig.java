package com.example.chat6.config;

import com.example.chat6.security.JwtAuthenticationFilter;
import com.example.chat6.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@EnableWebSecurity // Включает поддержку безопасности веб-уровня
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final UserDetailsServiceImpl userDetailsService;
    private final PasswordEncoder passwordEncoder;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    //это интерфейс из Spring Security котры который проверяет: «Верны ли предъявленные учётные данные?»
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
        return daoAuthenticationProvider;
    }

    //Внутри себя AuthenticationManager перебирает все зарегистрированные AuthenticationProvider и находит подходящий
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf(
                        csrf -> csrf.disable())// Отключаем CSRF (обычно для stateless  REST API)

                //данная конструкция отвечает на вопрос «какие права доступа нужны для каждого url».
                // Внутрь мы передаём лямбду, которая принимает объект auth — конфигуратор правил,
                // на котором в дальнейшем вызываются правила по очереди, сверху вниз, и применяется первое совпавшее.
                .authorizeHttpRequests(auth -> auth//активирует настройку правил доступа для URL-адресов.
                        .requestMatchers("/api/v1/auth/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers("/api/v1/admin/**").hasRole("ADMIN")
                        .requestMatchers("/api/v1/user/**").hasAnyRole("USER", "ADMIN")
                        .anyRequest().authenticated())//любые другие URL-адреса, не попавшие под правила выше, требуют обязательной аутентификации (логина).
                //.sessionManagement(session ->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // TODO: добавил, работает,
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();// — собирает конфигурацию и возвращает настроенный объект SecurityFilterChain
        //этот объект используется FilterChainProxy для обработки каждого входящего HTTP‑запроса.
    }
}

