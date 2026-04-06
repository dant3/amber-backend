package dev.amber.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class AmberBackendApplication

fun main(args: Array<String>) {
    runApplication<AmberBackendApplication>(*args)
}
