package com.raellacerda.firststepswithauth.entities

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.ManyToMany
import jakarta.persistence.Table
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

@Entity
@Table(name = "tb_user")
class User (
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val name: String,
    @Column(unique = true)
    val email: String,
    private val password: String,

    @ManyToMany
    @JoinTable(
        name = "tb_user_role",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "role_id")]
    )
    private val _roles: MutableSet<Role> = mutableSetOf(),
) : UserDetails {

    val roles: List<Role> get() = _roles.toList()

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if(other !is User) return false
        return id == other.id
    }
    override fun hashCode(): Int {
        return id.hashCode()
    }

    override fun getAuthorities(): Collection<out GrantedAuthority> {
        return roles
    }

    override fun getPassword(): String? {
        return password
    }

    override fun getUsername(): String {
        return email
    }


    fun hasRole(name: String): Boolean {
        return _roles.any { it.authority == name }
    }

    fun addRole(role: Role) {
        _roles.add(role)
    }

}