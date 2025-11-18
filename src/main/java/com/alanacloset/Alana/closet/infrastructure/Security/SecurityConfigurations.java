package com.alanacloset.Alana.closet.infrastructure.Security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfigurations {

    @Autowired
    private SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> {

                    //authentication
                    auth.requestMatchers((HttpMethod.POST), "/auth/registrar", "/auth/login").permitAll();
                    auth.requestMatchers((HttpMethod.POST), "/auth/register-admin").hasRole("ADMIN");


                    //orders
                    auth.requestMatchers(HttpMethod.GET, "/pedidos/todos").hasAnyRole( "ADMIN");
                    auth.requestMatchers(HttpMethod.GET, "/pedidos/{id}").hasAnyRole("USER", "ADMIN");
                    auth.requestMatchers(HttpMethod.POST, "/pedidos/**").hasAnyRole("USER", "ADMIN");
                    auth.requestMatchers(HttpMethod.PUT, "/pedidos/**").hasAnyRole("USER", "ADMIN");
                    auth.requestMatchers(HttpMethod.DELETE, "/pedidos/**").hasAnyRole("USER", "ADMIN");



                    //products
                    auth.requestMatchers(HttpMethod.GET, "/produtos/todos").hasRole("ADMIN");
                    auth.requestMatchers(HttpMethod.GET, "/produtos/", "/produtos/{id}").hasAnyRole("ADMIN", "USER");
                    auth.requestMatchers(HttpMethod.POST, "/produtos").hasRole("ADMIN");
                    auth.requestMatchers(HttpMethod.PUT, "/produtos/**").hasRole("ADMIN");
                    auth.requestMatchers(HttpMethod.DELETE, "/produtos/**").hasRole("ADMIN");


                    auth.requestMatchers("/admin", "admin/**").hasRole("ADMIN");

                    auth.anyRequest().authenticated();
                        }
                ).addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        var corsConfig = new CorsConfiguration();
        corsConfig.setAllowedOrigins(java.util.List.of("http://localhost:3000"));
        corsConfig.setAllowedMethods(java.util.List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        corsConfig.setAllowedHeaders(java.util.List.of("*"));
        corsConfig.setAllowCredentials(true);

        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", corsConfig);
        return source;
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}
