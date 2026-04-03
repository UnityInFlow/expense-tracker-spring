package dev.workshop.expense

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/expenses")
class ExpenseController(private val service: ExpenseService) {

    // GET /expenses — list all expenses
    @GetMapping
    fun getAll(): List<Expense> = service.getAll()

    // POST /expenses — add a new expense
    // Body: {"description": "Lunch", "amount": 150}
    @PostMapping
    fun add(@RequestBody request: CreateExpenseRequest): Expense =
        service.add(request.description, request.amount)

    // GET /expenses/total — sum of all expense amounts
    @GetMapping("/total")
    fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    // GET /expenses/count — number of stored expenses
    @GetMapping("/count")
    fun count(): Map<String, Int> = mapOf("count" to service.count())

    // GET /expenses/above/{threshold} — filter by minimum amount
    @GetMapping("/above/{threshold}")
    fun getAbove(@PathVariable threshold: Int): List<Expense> =
        service.getAbove(threshold)

    // GET /expenses/{id} — find by ID with proper 404
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<Expense> {
        val expense = service.findById(id)
        return if (expense != null) ResponseEntity.ok(expense)
               else ResponseEntity.notFound().build()
    }

    // DELETE /expenses/{id} — delete a single expense
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): Map<String, Any> =
        mapOf("success" to service.delete(id))

    // DELETE /expenses — delete all expenses
    @DeleteMapping
    fun deleteAll(): Map<String, Any> {
        service.deleteAll()
        return mapOf("deleted" to true)
    }
}
