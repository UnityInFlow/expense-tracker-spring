package dev.workshop.expense

import org.springframework.stereotype.Service

@Service
class ExpenseService {
    private val database = HashMap<Int, Expense>()
    private var nextId = 1

    fun add(description: String, amount: Int): Expense {
        val expense = Expense(nextId, description, amount, "2024-01-15")
        database[nextId] = expense
        nextId++
        return expense
    }

    fun getAll(): List<Expense> = database.values.toList()

    // TODO: fun findById(id: Int): Expense?
    //       Returns the expense with given ID, or null if not found
    //       Hint: database[id]

    // TODO: fun delete(id: Int): Boolean
    //       Removes expense by ID. Returns true if deleted, false if not found.
    //       Hint: database.remove(id) != null

    // TODO: fun total(): Int
    //       Returns the sum of all expense amounts
    //       Hint: database.values.sumOf { it.amount }
}
