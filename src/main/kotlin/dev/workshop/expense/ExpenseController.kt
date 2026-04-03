package dev.workshop.expense

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

// @Tag groups all endpoints under "Expenses" in Swagger UI
@Tag(name = "Expenses", description = "Expense management API")
@RestController
@RequestMapping("/expenses")
class ExpenseController(private val service: ExpenseService) {

    @Operation(summary = "List all expenses")
    @GetMapping
    fun getAll(): List<Expense> = service.getAll()

    @Operation(summary = "Add a new expense")
    @PostMapping
    fun add(@RequestBody request: CreateExpenseRequest): Expense =
        service.add(request.description, request.amount)

    @Operation(summary = "Get total amount of all expenses")
    @GetMapping("/total")
    fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    @Operation(summary = "Count all expenses")
    @GetMapping("/count")
    fun count(): Map<String, Int> = mapOf("count" to service.count())

    @Operation(summary = "Filter expenses above threshold")
    @GetMapping("/above/{threshold}")
    fun getAbove(@PathVariable threshold: Int): List<Expense> =
        service.getAbove(threshold)

    @Operation(summary = "Find expense by ID", description = "Returns 404 if not found")
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<Expense> {
        val expense = service.findById(id)
        return if (expense != null) ResponseEntity.ok(expense)
               else ResponseEntity.notFound().build()
    }

    @Operation(summary = "Delete expense by ID")
    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): Map<String, Any> =
        mapOf("success" to service.delete(id))

    @Operation(summary = "Delete all expenses")
    @DeleteMapping
    fun deleteAll(): Map<String, Any> {
        service.deleteAll()
        return mapOf("deleted" to true)
    }
}
