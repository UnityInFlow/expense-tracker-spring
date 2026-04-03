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

    // TODO: Update findById to use ResponseEntity:
    //       If expense exists → ResponseEntity.ok(expense)
    //       If not found → ResponseEntity.notFound().build()
    // This returns proper HTTP 404 status instead of empty 200.
    // Hint:
    // @GetMapping("/{id}")
    // fun findById(@PathVariable id: Int): ResponseEntity<Expense> {
    //     val expense = service.findById(id)
    //     return if (expense != null) ResponseEntity.ok(expense)
    //            else ResponseEntity.notFound().build()
    // }
    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): Expense? = service.findById(id)
}
