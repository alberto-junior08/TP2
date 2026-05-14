//CM Tutorial 2 - Exercício 1.3
//EXE 1.3 — Functions and Lambdas: A Configurable Data Pipeline

// Classe que representa um pipeline de processamento de texto
class Pipeline {

    // Cada etapa do pipeline tem um nome e uma função de transformação
    private val stages = mutableListOf<Pair<String, (List<String>) -> List<String>>>()

    // Adiciona uma nova etapa ao pipeline
    fun addStage(name: String, transform: (List<String>) -> List<String>) {
        stages.add(name to transform)
    }

    // Executa todas as etapas pela ordem em que foram adicionadas
    fun execute(input: List<String>): List<String> {
        var result = input

        for ((_, transform) in stages) {
            result = transform(result)
        }

        return result
    }

    // Mostra a descrição das etapas do pipeline
    fun describe() {
        println("Pipeline stages:")
        stages.forEachIndexed { index, stage ->
            println("${index + 1}. ${stage.first}")
        }
    }
}

// Função de topo que cria um Pipeline e aplica nele um bloco com receiver
fun buildPipeline(block: Pipeline.() -> Unit): Pipeline {
    val pipeline = Pipeline()
    pipeline.block()
    return pipeline
}

fun main() {
    val logs = listOf(
        " INFO : server started ",
        " ERROR : disk full ",
        " DEBUG : checking config ",
        " ERROR : out of memory ",
        " INFO : request received ",
        " ERROR : connection timeout "
    )

    val pipeline = buildPipeline {

        // Etapa 1: remover espaços no início e no fim
        addStage("Trim") { lines ->
            lines.map { it.trim() }
        }

        // Etapa 2: manter apenas linhas que contenham "ERROR"
        addStage("Filter errors") { lines ->
            lines.filter { "ERROR" in it }
        }

        // Etapa 3: converter tudo para maiúsculas
        addStage("Uppercase") { lines ->
            lines.map { it.uppercase() }
        }

        // Etapa 4: adicionar índice começando em 1
        addStage("Add index") { lines ->
            lines.mapIndexed { index, line ->
                "${index + 1}. $line"
            }
        }
    }

    pipeline.describe()

    val result = pipeline.execute(logs)

    println("Result:")
    result.forEach { println(it) }
}