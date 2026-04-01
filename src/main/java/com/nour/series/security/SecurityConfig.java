package com.nour.series.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.core.userdetails.UserDetailsService;
import javax.sql.DataSource;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder () {
        return new BCryptPasswordEncoder();
    }

    /*@Bean
    public UserDetailsService userDetailsService(DataSource dataSource) {
        JdbcUserDetailsManager jdbcUserDetailsManager = new JdbcUserDetailsManager(dataSource);

        jdbcUserDetailsManager.setUsersByUsernameQuery("select username , password, enabled from user where username =?");
        jdbcUserDetailsManager.setAuthoritiesByUsernameQuery("SELECT u.username, r.role as authority " +
                "FROM user_role ur, user u , role r " +
                "WHERE u.user_id = ur.user_id AND ur.role_id = r.role_id AND u.username = ?");

        return jdbcUserDetailsManager;
    }*/

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/login", "/webjars/**").permitAll()
                .requestMatchers("/showCreate", "/saveSerie").hasAnyAuthority("ADMIN", "AGENT")
                .requestMatchers("/modifierSerie", "/supprimerSerie").hasAuthority("ADMIN")
                .requestMatchers("/ListeSeries").hasAnyAuthority("ADMIN", "AGENT", "USER")
                .anyRequest().authenticated()
        )
        .formLogin((formLogin) -> formLogin
                .loginPage("/login")
                .defaultSuccessUrl("/")
        )
        .httpBasic(org.springframework.security.config.Customizer.withDefaults())
        .exceptionHandling(exception -> exception
                .accessDeniedPage("/accessDenied")
        );
        return http.build();
    }
}
