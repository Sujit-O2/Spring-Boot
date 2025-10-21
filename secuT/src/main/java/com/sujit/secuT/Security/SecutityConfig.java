package com.sujit.secuT.Security;

import com.sujit.secuT.services.MyuserDet;
import jakarta.servlet.Filter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecutityConfig {
    @Autowired
    private MyuserDet userDetailsServi;
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(cust->cust.disable());

        http.authorizeHttpRequests(
                req->
                        req.requestMatchers("/student").permitAll()
                                .anyRequest().authenticated());
        http.formLogin(Customizer.withDefaults ());
        http.httpBasic(Customizer.withDefaults());

//        public jwtFilter jwtFil ;
        http.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

        return http.build();

    }
//    @Bean
//    public UserDetailsService userDetailsService(){
//        UserDetails u1= User.withDefaultPasswordEncoder()
//                .username("sujit1")
//                .password("jagan")
//                .roles("f")
//                .build();
//        return new InMemoryUserDetailsManager(u1) ;
//    }
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();

    }

    @Bean
    public AuthenticationProvider authenticationProvider(){
        System.out.println("AuthenticationProvider loaded");

        DaoAuthenticationProvider pro=new DaoAuthenticationProvider();
        pro.setUserDetailsService(userDetailsServi);

        pro.setPasswordEncoder(new BCryptPasswordEncoder(12));
        return pro;
    }
}
