package com.examly.springapp.configuration;

import com.examly.springapp.entity.User;
import com.examly.springapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Autowired
    private UserRepo userRepo;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // UserDetailsService bean: load from DB with fallback to in-memory user
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        // In-memory fallback user
        InMemoryUserDetailsManager inMemoryManager = new InMemoryUserDetailsManager(
                org.springframework.security.core.userdetails.User.builder()
                        .username("Ajitha")
                        .password(passwordEncoder.encode("123"))
                        .roles("USER")
                        .build()
        );

        return username -> {
            User dbUser = (User) userRepo.findByEmail(username); // Make sure findByEmail returns User
            if (dbUser != null) {
                return org.springframework.security.core.userdetails.User.builder()
                        .username(dbUser.getEmail())
                        .password(dbUser.getPassword())
                        .roles("USER")
                        .build();
            }
            // Fallback to in-memory user
            return inMemoryManager.loadUserByUsername(username);
        };
    }

    // Security filter chain
   @Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
        .csrf().disable()
        .authorizeRequests()          // note: authorizeRequests() instead of authorizeHttpRequests()
        .antMatchers("/register", "/login").permitAll()
        .anyRequest().authenticated()
        .and()
        .formLogin();
    return http.build();
}

}
