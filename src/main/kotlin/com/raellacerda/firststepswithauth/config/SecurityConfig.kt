package com.raellacerda.firststepswithauth.config

import org.springframework.boot.security.autoconfigure.web.servlet.PathRequest
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Profile
import org.springframework.core.annotation.Order
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.web.server.ServerHttpSecurity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.server.SecurityWebFilterChain
import org.springframework.web.server.ServerWebExchange


@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    fun getBCryptPasswordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }

    @Bean
    @Profile("test")
    @Order(1)
    fun h2SecurityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http.securityMatcher(PathRequest.toH2Console())
            .csrf { csrf -> csrf.disable() }
            .headers { headers ->
                headers.frameOptions {
                    it.disable()
                }
            }
        return http.build()
    }

    @Bean
    fun filterChain(http: HttpSecurity) : SecurityFilterChain {
        http.csrf { csrf ->
            csrf.disable()
        }
        http.authorizeHttpRequests { auth ->
            auth.anyRequest().permitAll()
        }
        return http.build()
    }
}