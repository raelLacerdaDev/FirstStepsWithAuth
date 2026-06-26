package com.raellacerda.firststepswithauth.controllers

import com.raellacerda.firststepswithauth.dtos.ProductDto

import com.raellacerda.firststepswithauth.services.ProductService
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder


@RestController
@RequestMapping("/products")
class ProductController(
    private val productService: ProductService
) {

    @GetMapping
    fun findAll(): ResponseEntity<List<ProductDto>> {
        val result = productService.findAll()
        return ResponseEntity.ok().body(result)
    }

    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_OPERATOR')")
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Long): ResponseEntity<ProductDto> {
        val result = productService.findById(id)
        return ResponseEntity.ok().body(result)
    }


    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping
    fun insert(@RequestBody dto: ProductDto): ResponseEntity<ProductDto> {
        val result = productService.save(dto)
        val uri = ServletUriComponentsBuilder.fromCurrentRequestUri().build().toUri()
        return ResponseEntity.created(uri).body(result)
    }


}