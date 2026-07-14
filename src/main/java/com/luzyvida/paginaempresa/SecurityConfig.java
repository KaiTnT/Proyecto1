package com.luzyvida.paginaempresa;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/nosotros", "/servicios", "/faq",
                                "/testimonios", "/contacto", "/miembros",
                                "/estilos.css", "/images/**", "/registro", "/h2-console/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/galeria").permitAll()
                        .requestMatchers(HttpMethod.POST, "/galeria").authenticated()
                        .requestMatchers(HttpMethod.POST, "/galeria/*/eliminar").hasRole("ADMIN")
                        .requestMatchers("/empleados", "/empleados/**", "/admin", "/admin/**").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )
                .logout(logout -> logout.permitAll())
                .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
                .headers(headers -> headers.frameOptions(frame -> frame.disable()));

        return http.build();
    }
}