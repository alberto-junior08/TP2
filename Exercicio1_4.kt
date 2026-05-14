//CM Tutorial 2 - Exercício 1.4
//EXE 1.4 — Operator Overloading: A 2D Vector Library

import kotlin.math.sqrt

// Data class que representa um vetor 2D
data class Vec2(val x: Double, val y: Double) : Comparable<Vec2> {

    // Sobrecarga do operador +
    // Soma componente a componente
    operator fun plus(other: Vec2): Vec2 {
        return Vec2(this.x + other.x, this.y + other.y)
    }

    // Sobrecarga do operador -
    // Subtrai componente a componente
    operator fun minus(other: Vec2): Vec2 {
        return Vec2(this.x - other.x, this.y - other.y)
    }

    // Sobrecarga do operador *
    // Multiplicação por escalar à direita: vetor * número
    operator fun times(scalar: Double): Vec2 {
        return Vec2(this.x * scalar, this.y * scalar)
    }

    // Sobrecarga do operador unário -
    // Inverte o sinal de cada componente
    operator fun unaryMinus(): Vec2 {
        return Vec2(-this.x, -this.y)
    }

    // Implementação do compareTo
    // Permite comparar vetores pelo seu módulo
    override operator fun compareTo(other: Vec2): Int {
        return this.magnitude().compareTo(other.magnitude())
    }

    // Calcula o módulo do vetor
    fun magnitude(): Double {
        return sqrt(x * x + y * y)
    }

    // Produto escalar entre dois vetores
    fun dot(other: Vec2): Double {
        return this.x * other.x + this.y * other.y
    }

    // Retorna o vetor normalizado
    // Se o vetor for (0,0), lança exceção
    fun normalized(): Vec2 {
        val mag = magnitude()

        if (mag == 0.0) {
            throw IllegalStateException("Não é possível normalizar o vetor zero.")
        }

        return Vec2(x / mag, y / mag)
    }

    // Sobrecarga do operador []
    // v[0] devolve x
    // v[1] devolve y
    operator fun get(index: Int): Double {
        return when (index) {
            0 -> x
            1 -> y
            else -> throw IndexOutOfBoundsException("Índice inválido: $index")
        }
    }
}

// Desafio extra:
// Permite multiplicação escalar à esquerda: 2.0 * vetor
operator fun Double.times(vec: Vec2): Vec2 {
    return Vec2(this * vec.x, this * vec.y)
}

fun main() {
    val a = Vec2(3.0, 4.0)
    val b = Vec2(1.0, 2.0)

    println("a = $a")
    println("b = $b")
    println("a + b = ${a + b}")
    println("a - b = ${a - b}")
    println("a * 2.0 = ${a * 2.0}")
    println("-a = ${-a}")
    println("|a| = ${a.magnitude()}")
    println("a dot b = ${a.dot(b)}")
    println("norm(a) = ${a.normalized()}")
    println("a[0] = ${a[0]}")
    println("a[1] = ${a[1]}")
    println("a > b = ${a > b}")
    println("a < b = ${a < b}")

    val vectors = listOf(
        Vec2(1.0, 0.0),
        Vec2(3.0, 4.0),
        Vec2(0.0, 2.0)
    )

    println("Longest = ${vectors.maxOrNull()}")
    println("Shortest = ${vectors.minOrNull()}")

    // Teste do desafio
    println("2.0 * a = ${2.0 * a}")
}