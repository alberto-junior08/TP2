//CM Tutorial 2 - Exercício 1.2
// EXE 1.2 — Generics: A Type-Safe In-Memory Cache

// Classe genérica Cache, K é o tipo da chave, V é o tipo do valor
// Any significa que nem K nem V podem ser nulos
class Cache<K : Any, V : Any> {

    // Mapa mutável interno onde os dados são guardados
    private val storage: MutableMap<K, V> = mutableMapOf()

    // Insere ou substitui um valor associado a uma chave
    fun put(key: K, value: V) {
        storage[key] = value
    }

    // Obtém o valor associado a uma chave
    // Retorna null caso a chave não exista
    fun get(key: K): V? {
        return storage[key]
    }

    // Remove um elemento da cache
    fun evict(key: K) {
        storage.remove(key)
    }

    // Retorna a quantidade de elementos guardados
    fun size(): Int {
        return storage.size
    }

    // Se a chave existir, devolve o valor existente
    // Se não existir, cria um valor com a lambda default, guarda-o e devolve-o
    fun getOrPut(key: K, default: () -> V): V {
        return if (storage.containsKey(key)) {
            storage[key]!!
        } else {
            val newValue = default()
            storage[key] = newValue
            newValue
        }
    }

    // Se a chave existir, aplica uma transformação ao valor atual
    // Atualiza esse valor e retorna true
    // Caso a chave não exista, não faz nada e retorna false
    fun transform(key: K, action: (V) -> V): Boolean {
        val currentValue = storage[key]
        return if (currentValue != null) {
            storage[key] = action(currentValue)
            true
        } else {
            false
        }
    }

    // Retorna uma cópia imutável da cache
    // O utilizador não consegue alterar o mapa interno da classe
    fun snapshot(): Map<K, V> {
        return storage.toMap()
    }

    // Desafio extra do enunciado:
    // devolve apenas os pares cuja condição sobre o valor seja verdadeira
    fun filterValues(predicate: (V) -> Boolean): Map<K, V> {
        return storage.filterValues(predicate).toMap()
    }
}

fun main() {
    // Cache de frequência de palavras
    val wordCache = Cache<String, Int>()

    wordCache.put("kotlin", 1)
    wordCache.put("scala", 1)
    wordCache.put("haskell", 1)

    println("--- Word frequency cache ---")
    println("Size: ${wordCache.size()}")
    println("Frequency of \"kotlin\": ${wordCache.get("kotlin")}")
    println("getOrPut \"kotlin\": ${wordCache.getOrPut("kotlin") { 999 }}")
    println("getOrPut \"java\": ${wordCache.getOrPut("java") { 0 }}")
    println("Size after getOrPut: ${wordCache.size()}")
    println("Transform \"kotlin\" (+1): ${wordCache.transform("kotlin") { it + 1 }}")
    println("Transform \"cobol\" (+1): ${wordCache.transform("cobol") { it + 1 }}")
    println("Snapshot: ${wordCache.snapshot()}")

    // Uso do desafio
    println("Words with count > 0: ${wordCache.filterValues { it > 0 }}")

    println()

    // Cache de registo id -> nome
    val idCache = Cache<Int, String>()

    idCache.put(1, "Alice")
    idCache.put(2, "Bob")

    println("--- Id registry cache ---")
    println("Id 1 -> ${idCache.get(1)}")
    println("Id 2 -> ${idCache.get(2)}")
    idCache.evict(1)
    println("After evict id 1, size: ${idCache.size()}")
    println("Id 1 after evict -> ${idCache.get(1)}")
}