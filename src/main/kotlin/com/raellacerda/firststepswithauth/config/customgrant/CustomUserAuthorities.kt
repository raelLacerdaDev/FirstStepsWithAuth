package com.raellacerda.firststepswithauth.config.customgrant

import org.springframework.security.core.GrantedAuthority

class CustomUserAuthorities(
    val username: String,
    val authorities: List<GrantedAuthority>
)