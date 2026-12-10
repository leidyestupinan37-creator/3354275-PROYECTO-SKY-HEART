
package com.sena.skyheart.security;

import java.util.List;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import jakarta.servlet.DispatcherType;
import lombok.RequiredArgsConstructor;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final DetallesUsuarioService detallesUsuarioService;
    private final PasswordEncoder passwordEncoder;
    private final JwtFilter jwtFilter;
    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

    // ==================================================
    // 1. CONFIGURACIÓN DE LA CADENA DE SEGURIDAD
    // ==================================================

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http
                .cors(cors -> cors
                        .configurationSource(corsConfigurationSource()))

                .csrf(csrf -> csrf.disable())

                .formLogin(form -> form.disable())

                .httpBasic(basic -> basic.disable())

                .logout(logout -> logout.disable())

                .requestCache(cache -> cache.disable())

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                .exceptionHandling(excepciones -> excepciones
                        .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                        .accessDeniedHandler(jwtAccessDeniedHandler))

                .authenticationProvider(authenticationProvider())

                // ==========================================
                // REGLAS DE AUTORIZACIÓN
                // ==========================================

                .authorizeHttpRequests(auth -> auth

                        .dispatcherTypeMatchers(DispatcherType.ERROR)
                        .permitAll()

                        // DOCUMENTACIÓN SWAGGER
                        .requestMatchers(
                                "/swagger-ui.html",
                                "/swagger-ui/**",
                                "/v3/api-docs",
                                "/v3/api-docs/**",
                                "/v3/api-docs.yaml")
                        .permitAll()

                        // RUTAS PÚBLICAS
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/auth/login",
                                "/api/usuarios-auth/login",
                                "/api/usuarios-auth/registro",
                                "/api/usuarios-auth/registro-cliente",
                                "/api/usuarios-auth/recuperar-password",
                                "/api/usuarios-auth/verificar-codigo",
                                "/api/usuarios-auth/restablecer-password")
                        .permitAll()

                        // CATÁLOGOS PÚBLICOS
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/productos",
                                "/api/productos/**",
                                "/api/categorias",
                                "/api/categorias/**")
                        .permitAll()

                        // GESTIÓN DE USUARIOS
                        .requestMatchers(
                                "/api/usuarios",
                                "/api/usuarios/**")
                        .hasAuthority("ROLE_ADMINISTRADOR")

                        // GESTIÓN DE PEDIDOS
                        .requestMatchers(
                                "/api/pedidos",
                                "/api/pedidos/**")
                        .hasAnyAuthority(
                                "ROLE_ADMINISTRADOR",
                                "ROLE_CLIENTE",
                                "ROLE_DOMICILIARIO")

                        // GESTIÓN DE BODEGA E INGRESOS
                        .requestMatchers(
                                "/api/bodega",
                                "/api/bodega/**",
                                "/api/ingresos",
                                "/api/ingresos/**")
                        .hasAnyAuthority(
                                "ROLE_ADMINISTRADOR",
                                "ROLE_BODEGA")

                        // DEMÁS SOLICITUDES
                        .anyRequest()
                        .authenticated())

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    // ==================================================
    // 2. PROVEEDOR DE AUTENTICACIÓN
    // ==================================================

    @Bean
    public DaoAuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(detallesUsuarioService);

        provider.setPasswordEncoder(passwordEncoder);

        return provider;
    }

    // ==================================================
    // 3. ADMINISTRADOR DE AUTENTICACIÓN
    // ==================================================

    @Bean
    public AuthenticationManager authenticationManager() {

        return new ProviderManager(
                authenticationProvider());
    }

    // ==================================================
    // 4. CONFIGURACIÓN DE CORS
    // ==================================================

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(List.of(
                "http://localhost:5173",
                "http://localhost:3000"));

        configuration.setAllowedMethods(List.of(
                "GET",
                "POST",
                "PUT",
                "PATCH",
                "DELETE",
                "OPTIONS"));

        configuration.setAllowedHeaders(List.of(
                "Authorization",
                "Content-Type",
                "Accept"));

        configuration.setExposedHeaders(List.of(
                "WWW-Authenticate"));

        configuration.setAllowCredentials(false);

        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration);

        return source;
    }

    // ==================================================
    // 5. EVITAR EL REGISTRO DUPLICADO DEL FILTRO JWT
    // ==================================================

    @Bean
    public FilterRegistrationBean<JwtFilter> jwtFilterRegistration() {

        FilterRegistrationBean<JwtFilter> registration =
                new FilterRegistrationBean<>(jwtFilter);

        registration.setEnabled(false);

        return registration;
    }
}
