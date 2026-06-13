package com.raellacerda.firststepswithauth

import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.security.crypto.password.PasswordEncoder

@SpringBootApplication
class FirstStepsWithAuthApplication

fun main(args: Array<String>) {
    runApplication<FirstStepsWithAuthApplication>(*args)
}
