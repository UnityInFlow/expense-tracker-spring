package dev.workshop.expense

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/expenses")
class ExpenseController {

    // TODO: Create a GET endpoint at root ("/")
    //       that returns a list of 3 hardcoded Expense instances
    // Hint:
    // @GetMapping
    // fun getAll(): List<Expense> = listOf(
    //     Expense(1, "Lunch", 150, "2024-01-15"),
    //     Expense(2, "Coffee", 50, "2024-01-15"),
    //     Expense(3, "Taxi", 320, "2024-01-15")
    // )

    // TODO: Create a GET endpoint at "/most-expensive"
    //       that returns the most expensive expense from the list
    // Hint: use .maxBy { it.amount }
}
