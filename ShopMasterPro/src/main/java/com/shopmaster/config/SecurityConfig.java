package com.shopmaster.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

import com.shopmaster.service.ShopService;

import implementation.ShopServiceImpl;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {
	@Bean
    public ShopService shopService() {
        return new ShopServiceImpl();
    }
    @Override
    protected void configure(HttpSecurity http) throws Exception {
        http
            .csrf().disable()  
            .authorizeRequests()
                .antMatchers("/api/**").permitAll()  
                .anyRequest().authenticated()  
            .and()
            .httpBasic().disable()  
            .formLogin().disable();         
    }
}