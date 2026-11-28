fun main() {
    println("=== QUESTÃO 1 ===")
    questao1()
    println("\n=== QUESTÃO 2 ===")
    questao2()
    println("\n=== QUESTÃO 3 ===")
    questao3()
    println("\n=== QUESTÃO 4 ===")
    questao4()
    println("\n=== QUESTÃO 5 ===")
    questao5()
}

// Questão 1 — Inversão de Vetor
fun questao1() {
    val numeros = intArrayOf(10, 20, 30, 40, 50, 60)
    var inicio = 0
    var fim = numeros.size - 1

    while (inicio < fim) {
        val temp = numeros[inicio]
        numeros[inicio] = numeros[fim]
        numeros[fim] = temp
        
        inicio++
        fim--
    }

    println("Vetor invertido: ${numeros.joinToString(", ")}")
}

// Questão 2 — Busca e Interrupção
fun questao2() {
    val codigos = arrayOf("TX100", "TX205", "TX309", "TX412", "TX550")
    val busca = "TX309"

    for (i in codigos.indices) {
        if (codigos[i] == busca) {
            println("Código $busca encontrado na posição (índice): $i")
            break
        }
    }
}

// Questão 3 — Média de Temperaturas
fun questao3() {
    val temperaturas = doubleArrayOf(28.5, 31.0, 29.8, 33.2, 30.0, 32.5, 27.9)
    var soma = 0.0

    for (temp in temperaturas) {
        soma += temp
    }

    val media = soma / temperaturas.size
    println("Média semanal: %.2f°C".format(media))
    println("Índices dos dias acima da média:")

    for (i in temperaturas.indices) {
        if (temperaturas[i] > media) {
            println("Dia (índice) $i: ${temperaturas[i]}°C")
        }
    }
}

// Questão 4 — Filtragem de Pares com Step
fun questao4() {
    val numeros = IntArray(20) { it + 1 }
    var somaIndicesPares = 0

    for (i in numeros.indices step 2) {
        somaIndicesPares += numeros[i]
    }

    println("Soma dos valores nos índices pares: $somaIndicesPares")
}

// Questão 5 — Listagem com Índices
fun questao5() {
    val tarefas = arrayOf(
        "Revisar arquitetura MVVM",
        "Implementar tela de login",
        "Testar Null Safety nas requisições",
        "Subir commits no GitHub"
    )

    for ((indice, tarefa) in tarefas.withIndex()) {
        println("${indice + 1}. $tarefa")
    }
}
