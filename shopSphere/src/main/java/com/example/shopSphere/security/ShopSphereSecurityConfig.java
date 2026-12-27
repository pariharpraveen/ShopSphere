
package com.example.shopSphere.security;

import com.example.shopSphere.filter.JWTTokenValidatorFilter;
import lombok.RequiredArgsConstructor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.password.CompromisedPasswordChecker;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.password.HaveIBeenPwnedRestApiPasswordChecker;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.security.web.csrf.CookieCsrfTokenRepository;
import org.springframework.security.web.csrf.CsrfTokenRequestAttributeHandler;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class ShopSphereSecurityConfig {

    private final List<String> publicPaths;

    @Bean
    SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http)
            throws Exception {

        return http

                // CSRF Configuration
                .csrf(csrfConfig -> csrfConfig
                        .csrfTokenRepository(
                                CookieCsrfTokenRepository.withHttpOnlyFalse()
                        )
                        .csrfTokenRequestHandler(
                                new CsrfTokenRequestAttributeHandler()
                        )
                        // Ignore CSRF for H2 Console
                        .ignoringRequestMatchers("/h2-console/**")
                )

                // CORS Configuration
                .cors(corsConfig -> corsConfig
                        .configurationSource(corsConfigurationSource())
                )

                // Authorization Configuration
                .authorizeHttpRequests(requests -> {

                    // Allow H2 Console
                    requests.requestMatchers("/h2-console/**").permitAll();

                    // Allow existing public endpoints
                    publicPaths.forEach(path ->
                            requests.requestMatchers(path).permitAll()
                    );

                    // Admin endpoints
                    requests.requestMatchers("/api/v1/admin/**")
                            .hasRole("ADMIN");

                    // All other endpoints
                    requests.anyRequest()
                            .hasAnyRole("USER", "ADMIN");
                })

                // Allow H2 Console frames
                .headers(headers -> headers
                        .frameOptions(frame -> frame.sameOrigin())
                )

                // JWT Filter
                .addFilterBefore(
                        new JWTTokenValidatorFilter(publicPaths),
                        BasicAuthenticationFilter.class
                )

                // Form Login
                .formLogin(withDefaults())

                // HTTP Basic Authentication
                .httpBasic(withDefaults())

                .build();
    }


    // Authentication Manager
    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationProvider authenticationProvider) {

        return new ProviderManager(authenticationProvider);
    }


    // Password Encoder
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }


    // Compromised Password Checker
    @Bean
    public CompromisedPasswordChecker compromisedPasswordChecker() {

        return new HaveIBeenPwnedRestApiPasswordChecker();
    }


    // CORS Configuration
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration config = new CorsConfiguration();

        config.setAllowedOrigins(
                Arrays.asList("http://localhost:5173")
        );

        config.setAllowedMethods(
                Collections.singletonList("*")
        );

        config.setAllowedHeaders(
                Collections.singletonList("*")
        );

        config.setAllowCredentials(true);

        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration("/**", config);

        return source;
    }
}
