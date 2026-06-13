package com.raellacerda.firststepswithauth.mappers

import com.raellacerda.firststepswithauth.dtos.ProductDto
import com.raellacerda.firststepswithauth.entities.Product

fun Product.toDto() = ProductDto(
    this.id,
    this.name,
)