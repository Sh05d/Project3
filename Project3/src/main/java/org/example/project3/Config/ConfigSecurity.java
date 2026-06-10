package org.example.project3.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class ConfigSecurity {
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)throws Exception{
        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement( session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
                )
                .authorizeHttpRequests( auth -> auth
                        .requestMatchers("/api/v1/customer/register",
                                "/api/v1/employee/register").permitAll()
                        .requestMatchers("/api/v1/employee/get",
                                "/api/v1/employee/update/{id}",
                                "/api/v1/employee/delete/{id}",
                                "/api/v1/customer/get",
                                "/api/v1/customer/update/{id}",
                                "/api/v1/customer/delete/{id}",
                                "/api/v1/account/get",
                                "/api/v1/account/update/{id}",
                                "/api/v1/account/delete/{id}").hasAuthority("ADMIN")
                        .requestMatchers("/api/v1/account/activate/{accountId}",
                                "/api/v1/account/block/{accountId}").hasAuthority("EMPLOYEE")
                        .requestMatchers("/api/v1/account/create-account",
                                "/api/v1/account/account-details/{accountId}",
                                "/api/v1/account/customer-accounts",
                                "/api/v1/account/deposit/{accountId}",
                                "/api/v1/account/withdraw/{accountId}",
                                "/api/v1/account/transfer/{fromAccountId}/{toAccountId}").hasAuthority("CUSTOMER")
                        .anyRequest().authenticated()
                )
                .logout(logout -> logout
                        .logoutUrl("/api/v1/auth/logout")
                        .deleteCookies("JSESSIONID")
                        .invalidateHttpSession(true)
                )
                .httpBasic(httpBasic -> {});
        return http.build();
    }
}
