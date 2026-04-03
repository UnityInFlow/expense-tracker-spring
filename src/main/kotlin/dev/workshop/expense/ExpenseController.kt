package dev.workshop.expense

import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/expenses")
class ExpenseController(private val service: ExpenseService) {

    // GET /expenses — list all
    @GetMapping
    fun getAll(): List<Expense> = service.getAll()

    // POST /expenses — add new expense (JSON body)
    @PostMapping
    fun add(@RequestBody request: CreateExpenseRequest): Expense =
        service.add(request.description, request.amount)

    // TODO: Add GET /expenses/total endpoint
    //       Returns: mapOf("total" to service.total())
    // Hint:
    // @GetMapping("/total")
    // fun getTotal(): Map<String, Int> = mapOf("total" to service.total())

    // TODO: Add GET /expenses/{id} endpoint
    //       If found → return the expense
    //       If not found → return null (Spring returns 200 with empty body)
    // Hint:
    // @GetMapping("/{id}")
    // fun findById(@PathVariable id: Int): Expense? = service.findById(id)

    // TODO: Add DELETE /expenses/{id} endpoint
    //       Returns: mapOf("success" to service.delete(id))
    // Hint:
    // @DeleteMapping("/{id}")
    // fun delete(@PathVariable id: Int): Map<String, Any> =
    //     mapOf("success" to service.delete(id))
}
