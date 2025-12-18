package com.surekha.portfolio.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

    @Configuration
    public class SecurityConfig {

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

            http
                    .authorizeHttpRequests(auth -> auth
                            // ADMIN ONLY
                            .requestMatchers("/admin/**").hasRole("ADMIN")
                            // PUBLIC PAGES
                            .requestMatchers(
                                    "/",
                                    "/home",
                                    "/about",
                                    "/projects",
                                    "/contact",
                                    "/login",
                                    "/css/**",
                                    "/js/**",
                                    "/images/**",
                                    "/h2-console/**"
                            ).permitAll()

                            // EVERYTHING ELSE NEEDS LOGIN
                            .anyRequest().permitAll()
                    )
                    .formLogin(form -> form
                            .loginPage("/login")
                            .loginProcessingUrl("/login")
                            .defaultSuccessUrl("/admin/messages", true)
                            .permitAll()
                    )
                    //.logout(Customizer.withDefaults());
                    .logout(logout -> logout
                            .logoutSuccessUrl("/login?logout")
                    );

            // Needed for H2 Console
            http.csrf(csrf -> csrf.disable());
            http.headers(headers -> headers.frameOptions(frame -> frame.disable()));

            return http.build();
        }

        @Bean
        public InMemoryUserDetailsManager userDetailsService() {

            UserDetails admin = User.withDefaultPasswordEncoder()
                    .username("admin")
                    .password("admin123")
                    .roles("ADMIN")
                    .build();

            return new InMemoryUserDetailsManager(admin);
        }
    }


