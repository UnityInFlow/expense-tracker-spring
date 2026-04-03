package dev.workshop.expense

import org.springframework.stereotype.Service

// @Service = Spring managed component, injected into controllers
@Service
class ExpenseService {
    // HashMap = key-value storage, fast lookup by ID
    private val database = HashMap<Int, Expense>()
    private var nextId = 1

    // Adds a new expense and returns it with the assigned ID
    fun add(description: String, amount: Int): Expense {
        val expense = Expense(nextId, description, amount, "2024-01-15")
        database[nextId] = expense
        nextId++
        return expense
    }

    // Returns all expenses as a list
    fun getAll(): List<Expense> = database.values.toList()

    // Returns expense by ID, or null if not found
    // database[id] returns null if key doesn't exist — Kotlin handles this safely
    fun findById(id: Int): Expense? = database[id]

    // Removes expense by ID. Returns true if something was deleted, false otherwise.
    fun delete(id: Int): Boolean = database.remove(id) != null

    // Sums all expense amounts using sumOf
    fun total(): Int = database.values.sumOf { it.amount }
}
