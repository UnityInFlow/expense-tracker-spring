package dev.workshop.expense

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RestController

@RestController
class HelloController {

    // TODO: Create a GET endpoint at "/hello"
    //       that returns "Hello, welcome to the workshop!"
    // Hint:
    // @GetMapping("/hello")
    // fun hello(): String = "Hello, welcome to the workshop!"

    // TODO: Create a GET endpoint at "/hello/{name}"
    //       that returns "Hello <name>, welcome to the workshop!"
    // Hint:
    // @GetMapping("/hello/{name}")
    // fun greet(@PathVariable name: String): String = "Hello $name, welcome to the workshop!"

    // TODO: Create a GET endpoint at "/vat/{amount}"
    //       that returns a map with the original amount and amount with 21% VAT
    // Hint:
    // @GetMapping("/vat/{amount}")
    // fun withVat(@PathVariable amount: Int): Map<String, Int> =
    //     mapOf("original" to amount, "withVat" to (amount * 1.21).toInt())
}
