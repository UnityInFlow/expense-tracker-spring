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

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: Int): Map<String, Any> =
        mapOf("success" to service.delete(id))

    @GetMapping("/total")
    fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    @GetMapping("/count")
    fun count(): Map<String, Int> = mapOf("count" to service.count())

    @GetMapping("/above/{threshold}")
    fun getAbove(@PathVariable threshold: Int): List<Expense> =
        service.getAbove(threshold)

    // ResponseEntity lets us control the HTTP status code
    // Without it: Spring always returns 200 even when the item doesn't exist
    // With it: we return 404 for missing resources — correct REST behaviour
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<Expense> {
        val expense = service.findById(id)
        return if (expense != null) ResponseEntity.ok(expense)
               else ResponseEntity.notFound().build()
    }
}
