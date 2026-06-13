package com.raellacerda.firststepswithauth.entities

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "tb_product")
class Product (
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val name: String,
) {
    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if(other !is Product) return false
        return id == other.id
    }
    override fun hashCode(): Int {
        return id.hashCode()
    }
}