package dev.workshop.expense

import org.springframework.web.bind.annotation.*

// Constructor injection: Spring automatically provides ExpenseService
@RestController
@RequestMapping("/expenses")
class ExpenseController(private val service: ExpenseService) {

    // GET /expenses — list all
    @GetMapping
    fun getAll(): List<Expense> = service.getAll()

    // POST /expenses — add new expense (JSON body)
    // @RequestBody = reads JSON from request body and converts to Kotlin object
    @PostMapping
    fun add(@RequestBody request: CreateExpenseRequest): Expense =
        service.add(request.description, request.amount)

    // GET /expenses/total — sum of all amounts
    @GetMapping("/total")
    fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    // GET /expenses/{id} — find by ID
    // Returns null if not found (Spring returns 200 with empty body)
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): Expense? = service.findById(id)

    // DELETE /expenses/{id} — remove by ID
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): Map<String, Any> =
        mapOf("success" to service.delete(id))
}
