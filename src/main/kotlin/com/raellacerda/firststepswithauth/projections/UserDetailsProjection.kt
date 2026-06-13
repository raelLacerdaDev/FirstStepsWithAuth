package com.raellacerda.firststepswithauth.projections

import org.springframework.security.core.GrantedAuthority

interface UserDetailsProjection {
    val name: String
    val username: String
    val password: String
    val roleId : Long
    val authority : String
}