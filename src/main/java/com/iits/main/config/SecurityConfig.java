package com.iits.main.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity(debug = true)
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

	    http.csrf(cs -> cs.disable());

	    http.authorizeHttpRequests(auth ->
	        auth
	            // Static resources + favicon.ico
	            .requestMatchers("/login", "/css/**", "/js/**").permitAll()

	            // Public GET APIs
	            .requestMatchers(HttpMethod.GET, "/api/employees/**").permitAll()

	            // Admin Protected
	         // ADMIN only for modifying data
	            .requestMatchers(HttpMethod.POST, "/api/employees").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.PUT, "/api/employees/**").hasRole("ADMIN")
	            .requestMatchers(HttpMethod.DELETE, "/api/employees/**").hasRole("ADMIN")

	            .anyRequest().authenticated()
	    );

	    // Custom login page
	    http.formLogin(form ->
	        form.loginPage("/login")
	            .loginProcessingUrl("/doLogin")
	            .defaultSuccessUrl("/home", true)
	            .permitAll()
	    );
	    // For Postman / API testing
	    http.httpBasic(Customizer.withDefaults());

	    http.logout(logout ->
	        logout.logoutUrl("/logout")
	              .logoutSuccessUrl("/login?logout")
	    );

	    // Prevent redirect for REST API requests
	    http.exceptionHandling(ex ->
	        ex.authenticationEntryPoint((req, res, e) -> {
	            res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
	        })
	    );

	    return http.build();
	}

	@Bean
	public UserDetailsService userDetailsService() {
		UserDetails admin = User.withUsername("admin").password("{noop}admin123").roles("ADMIN").build();

		return new InMemoryUserDetailsManager(admin);
	}
}
