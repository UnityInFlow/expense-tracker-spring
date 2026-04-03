package dev.workshop.expense

// data class = structured data model
// Spring Boot automatically converts it to JSON when returned from a Controller
data class Expense(
    val id: Int,
    val description: String,
    val amount: Int,
    val date: String
)
