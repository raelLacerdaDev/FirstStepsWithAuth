package com.raellacerda.firststepswithauth.services

import com.raellacerda.firststepswithauth.entities.Role
import com.raellacerda.firststepswithauth.entities.User
import com.raellacerda.firststepswithauth.repositories.UserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service


@Service
class UserService(private val userRepository: UserRepository) : UserDetailsService{
    override fun loadUserByUsername(username: String): UserDetails {

        val result = userRepository.findByEmail(username)
        if (result.isEmpty()) throw UsernameNotFoundException("$username not found")

        val user = User(
            name = result[0].name,
            email = result[0].username,
            password = result[0].password,
        )
        for (data in result) {
            user.addRole(Role(data.roleId, data.authority))
        }

        return user
    }
}