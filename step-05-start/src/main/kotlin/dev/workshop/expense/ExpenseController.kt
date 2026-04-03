package dev.workshop.expense

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/expenses")
class ExpenseController(private val service: ExpenseService) {

    @GetMapping
    fun getAll(): List<Expense> = service.getAll()

    @PostMapping
    fun add(@RequestBody request: CreateExpenseRequest): Expense =
        service.add(request.description, request.amount)

    @GetMapping("/total")
    fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    @GetMapping("/count")
    fun count(): Map<String, Int> = mapOf("count" to service.count())

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<Expense> {
        val expense = service.findById(id)
        return if (expense != null) ResponseEntity.ok(expense)
               else ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): Map<String, Any> =
        mapOf("success" to service.delete(id))

    // TODO: Add GET /expenses/above/{threshold} endpoint
    //       Returns expenses with amount > threshold
    // Hint:
    // @GetMapping("/above/{threshold}")
    // fun getAbove(@PathVariable threshold: Int): List<Expense> =
    //     service.getAbove(threshold)

    // TODO: Add DELETE /expenses endpoint (delete all)
    //       Calls service.deleteAll(), returns mapOf("deleted" to true)
    // Hint:
    // @DeleteMapping
    // fun deleteAll(): Map<String, Any> {
    //     service.deleteAll()
    //     return mapOf("deleted" to true)
    // }
}
