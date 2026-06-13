package com.raellacerda.firststepswithauth.services

import com.raellacerda.firststepswithauth.dtos.ProductDto
import com.raellacerda.firststepswithauth.entities.Product
import com.raellacerda.firststepswithauth.mappers.toDto
import com.raellacerda.firststepswithauth.repositories.ProductRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class ProductService (
    private val productRepository: ProductRepository,
) {
    @Transactional(readOnly = true)
    fun findAll() : List<ProductDto> {
        return productRepository.findAll().map { it.toDto() }
    }

    @Transactional(readOnly = true)
    fun findById(id: Long) : ProductDto {
        return productRepository.findById(id)
            .map { it.toDto() }
            .orElseThrow {
                throw IllegalArgumentException("Error: Product with $id not found!")
            }
    }

    @Transactional
    fun save(dto: ProductDto) : ProductDto {
        val item = Product(name = dto.name)
        return productRepository.save(item).toDto()
    }
}