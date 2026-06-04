package com.example.basicauth;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    /**
     * Налаштування правил доступу та вмикання Basic Auth.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // CSRF вимикаємо — REST API не використовує форми
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                // Публічний endpoint — без автентифікації
                .requestMatchers("/api/public/**").permitAll()
                // Адмін-endpoint — лише роль ADMIN
                .requestMatchers("/api/admin/**").hasRole("ADMIN")
                // Всі інші запити — будь-який автентифікований
                .anyRequest().authenticated()
            )
            // Вмикаємо HTTP Basic Authentication
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    /**
     * In-memory користувачі (для демо).
     * У продакшені — підключати UserDetailsService з БД.
     */
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder encoder) {
        UserDetails user = User.builder()
            .username("user")
            .password(encoder.encode("password"))
            .roles("USER")
            .build();

        UserDetails admin = User.builder()
            .username("admin")
            .password(encoder.encode("admin123"))
            .roles("ADMIN")
            .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    /**
     * BCrypt — рекомендований алгоритм хешування паролів.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
