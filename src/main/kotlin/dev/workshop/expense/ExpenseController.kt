package dev.workshop.expense

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

// @RequestMapping("/expenses") = base URL for all endpoints in this controller
@RestController
@RequestMapping("/expenses")
class ExpenseController {

    // Hardcoded list — we'll replace this with a service in Step 3
    private val expenses = listOf(
        Expense(1, "Lunch", 150, "2024-01-15"),
        Expense(2, "Coffee", 50, "2024-01-15"),
        Expense(3, "Taxi", 320, "2024-01-15")
    )

    // GET /expenses — returns JSON array automatically
    @GetMapping
    fun getAll(): List<Expense> = expenses

    // GET /expenses/most-expensive
    @GetMapping("/most-expensive")
    fun mostExpensive(): Expense = expenses.maxBy { it.amount }
}
