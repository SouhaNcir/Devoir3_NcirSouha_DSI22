package com.souhancir_voitures.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(requests -> requests
                // Autoriser les endpoints REST API sans authentification
            		.requestMatchers("/api", "/api/**", "/voitures/api", "/voitures/api/**", "/error").permitAll()
                // Endpoints des pages web protégées
                .requestMatchers("/showCreate","/saveVoiture").hasAnyAuthority("ADMIN","AGENT")
                .requestMatchers("/modifierVoiture","/supprimerVoiture").hasAuthority("ADMIN")
                .requestMatchers("/listeVoitures").hasAnyAuthority("ADMIN","AGENT","USER")
                // Endpoints publics
                .requestMatchers("/login","/webjars/**").permitAll()
                // Tous les autres endpoints nécessitent une authentification
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/listeVoitures")
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            .exceptionHandling(exception -> exception
                .authenticationEntryPoint((request, response, authException) -> {
                    String uri = request.getRequestURI();
                    if (uri.startsWith("/voitures/api") || uri.startsWith("/api")) {
                        response.sendError(401, "Unauthorized");
                    } else {
                        response.sendRedirect("/voitures/login");
                    }
                })
            );

        return http.build();
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

/*
	@Bean
	public UserDetailsService userDetailsService(DataSource dataSource) {
		JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

		jdbcUserDetailsManager
				.setUsersByUsernameQuery("select username , password , enabled from user where username =?");
		jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("SELECT u.username, r.role as authority " +
                                            				"FROM user_role ur, user u , role r " +
				                               "WHERE u.user_id = ur.user_id AND ur.role_id = r.role_id AND u.username = ?");

		return jdbcUserDetailsManager;
	}
	
	@Bean
	public InMemoryUserDetailsManager userDetailsService() {

		 PasswordEncoder passwordEncoder = passwordEncoder ();

		 UserDetails admin = User
				 .withUsername("admin")
				 .password(passwordEncoder.encode("123"))
				 .authorities("ADMIN")
				 .build();

		UserDetails userSouha = User
				.withUsername("souha")
				.password(passwordEncoder.encode("123"))
				.authorities("AGENT", "USER")
				.build();
		UserDetails user1 = User
				 .withUsername("user1")
				 .password(passwordEncoder.encode("123"))
				 .authorities("USER")
				 .build(); 

		return new InMemoryUserDetailsManager(admin, userSouha, user1);
	}*/
}