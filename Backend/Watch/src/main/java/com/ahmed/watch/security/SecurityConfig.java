package com.ahmed.watch.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

	@Autowired
	KeycloakRoleConverter keycloakRoleConverter;

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

	    http.sessionManagement(session ->
	            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

	        .csrf(csrf -> csrf.disable())

	        .cors(cors -> cors.configurationSource(request -> {
	            CorsConfiguration corsConfig = new CorsConfiguration();
	            corsConfig.setAllowedOrigins(java.util.Arrays.asList("http://localhost:4200", "http://localhost:4201"));
	            corsConfig.setAllowedMethods(java.util.Collections.singletonList("*"));
	            corsConfig.setAllowedHeaders(java.util.Collections.singletonList("*"));
	            corsConfig.setExposedHeaders(java.util.Collections.singletonList("Authorization"));
	            return corsConfig;
	        }))

	        .authorizeHttpRequests(requests ->

	            // AUTH diagnostic
	            requests.requestMatchers(HttpMethod.GET, "/api/auth").authenticated()

	            // GET ALL
	            .requestMatchers(HttpMethod.GET, "/api/all").hasAnyAuthority("ADMIN", "USER")

	            // GET BY ID
	            .requestMatchers(HttpMethod.GET, "/api/getbyid/**").hasAnyAuthority("ADMIN", "USER")

	            // SEARCH
	            .requestMatchers(HttpMethod.GET, "/api/watchByName/**").hasAnyAuthority("ADMIN", "USER")

	            // Model
	            .requestMatchers(HttpMethod.GET, "/api/watchStats/**").hasAnyAuthority("ADMIN", "USER")

	            // ADD
	            .requestMatchers(HttpMethod.POST, "/api/addwatch").hasAuthority("ADMIN")

	            // UPDATE
	            .requestMatchers(HttpMethod.PUT, "/api/updatewatch").hasAuthority("ADMIN")

	            // DELETE
	            .requestMatchers(HttpMethod.DELETE, "/api/delwatch/**").hasAuthority("ADMIN")

	            // IMAGES
	            .requestMatchers(HttpMethod.POST, "/api/image/**").hasAuthority("ADMIN")
	            .requestMatchers(HttpMethod.GET, "/api/image/**").hasAnyAuthority("ADMIN", "USER")
	            .requestMatchers(HttpMethod.DELETE, "/api/image/**").hasAuthority("ADMIN")

	            .anyRequest().authenticated()
	        )

	        .oauth2ResourceServer(rs -> rs.jwt(jwt ->
	                jwt.jwtAuthenticationConverter(keycloakRoleConverter)));
	
	    
		
		return http.build();

	}
}
