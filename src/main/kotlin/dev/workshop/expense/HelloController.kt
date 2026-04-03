package dev.workshop.expense

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

// @RestController = this class handles HTTP requests
@RestController
class HelloController {

    // GET /hello — returns a greeting string
    // val greeting is immutable — like a constant
    @GetMapping("/hello")
    fun hello(): String {
        val greeting = "Hello, welcome to the workshop!"
        return greeting
    }

    // GET /hello/{name} — path variable + string template
    // $name inserts the variable value into the string
    @GetMapping("/hello/{name}")
    fun greet(@PathVariable name: String): String =
        "Hello $name, welcome to the workshop!"

    // GET /vat/{amount} — function + map response
    // Returns JSON automatically: {"original": 100, "withVat": 121}
    @GetMapping("/vat/{amount}")
    fun withVat(@PathVariable amount: Int): Map<String, Int> =
        mapOf("original" to amount, "withVat" to (amount * 1.21).toInt())
}
