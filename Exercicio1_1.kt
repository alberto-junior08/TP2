//CM Tutorial 2 - Exercício 1.1
// EXE 1.1 — Event Log Processing with Extension Functions and Higher-Order Functions

// Classe selada que representa os diferentes tipos de eventos
// "sealed class" garante que tds os tipos possíveis são conhecidos em tempo de compilação
sealed class Event {

    // Evento de login de um utilizador
    data class Login(val username: String, val timestamp: Long) : Event()

    // Evento de compra de um utilizador
    data class Purchase(val username: String, val amount: Double, val timestamp: Long) : Event()

    // Evento de logout de um utilizador
    data class Logout(val username: String, val timestamp: Long) : Event()
}


// Fç de extensão para filtrar todos os eventos de um determinado utilizador
fun List<Event>.filterByUser(username: String): List<Event> {
    return this.filter { event ->
        when (event) {
            is Event.Login -> event.username == username
            is Event.Purchase -> event.username == username
            is Event.Logout -> event.username == username
        }
    }
}


// Fç de extensão para calcular o total gasto por um utilizador
fun List<Event>.totalSpent(username: String): Double {
    return this
        .filterIsInstance<Event.Purchase>() // mantém apenas eventos do tipo Purchase
        .filter { it.username == username } // filtra só as compras do utilizador indicado
        .sumOf { it.amount } // soma todos os valores das compras
}


// Fç de ordem superior que recebe uma lista de eventos
// e um lambda p tratar cada evento
fun processEvents(events: List<Event>, handler: (Event) -> Unit) {
    for (event in events) {
        handler(event)
    }
}


fun main() {
    val events = listOf(
        Event.Login("alice", 1000),
        Event.Purchase("alice", 49.99, 1100),
        Event.Purchase("bob", 19.99, 1200),
        Event.Login("bob", 1050),
        Event.Purchase("alice", 15.00, 1300),
        Event.Logout("alice", 1400),
        Event.Logout("bob", 1500)
    )

    // Processa tds os eventos usando um lambda
    processEvents(events) { event ->
        when (event) {
            is Event.Login ->
                println("[LOGIN] ${event.username} logged in at t=${event.timestamp}")

            is Event.Purchase ->
                println("[PURCHASE] ${event.username} spent $${event.amount} at t=${event.timestamp}")

            is Event.Logout ->
                println("[LOGOUT] ${event.username} logged out at t=${event.timestamp}")
        }
    }

    println("Total spent by alice: $${events.totalSpent("alice")}")
    println("Total spent by bob: $${events.totalSpent("bob")}")

    println("Events for alice:")
    events.filterByUser("alice").forEach { println(it) }
}