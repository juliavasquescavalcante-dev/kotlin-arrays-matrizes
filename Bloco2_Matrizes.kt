fun main() {
    println("=== QUESTÃO 6 ===")
    questao6()
    println("\n=== QUESTÃO 7 ===")
    questao7()
    println("\n=== QUESTÃO 8 ===")
    questao8()
    println("\n=== QUESTÃO 9 ===")
    questao9()
    println("\n=== QUESTÃO 10 ===")
    questao10()
}

// Questão 6 — Soma por Linhas
fun questao6() {
    val matriz = arrayOf(
        intArrayOf(1, 2, 3, 4),
        intArrayOf(5, 6, 7, 8),
        intArrayOf(9, 10, 11, 12)
    )

    for (linha in matriz.indices) {
        var somaLinha = 0
        for (coluna in matriz[linha].indices) {
            somaLinha += matriz[linha][coluna]
        }
        println("Soma da linha $linha: $somaLinha")
    }
}

// Questão 7 — Matriz Transposta
fun questao7() {
    val original = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )
    val transposta = Array(3) { IntArray(2) }

    for (i in original.indices) {
        for (j in original[i].indices) {
            transposta[j][i] = original[i][j]
        }
    }

    println("Matriz Original (2x3):")
    for (linha in original) println(linha.joinToString(" "))

    println("\nMatriz Transposta (3x2):")
    for (linha in transposta) println(linha.joinToString(" "))
}

// Questão 8 — Análise de Diagonais
fun questao8() {
    val matriz = arrayOf(
        intArrayOf(10, 2, 3, 4),
        intArrayOf(5, 20, 7, 8),
        intArrayOf(9, 10, 30, 12),
        intArrayOf(13, 14, 15, 40)
    )
    var somaDiagonalPrincipal = 0

    println("Matriz 4x4:")
    for (i in matriz.indices) {
        for (j in matriz[i].indices) {
            print("${matriz[i][j]}\t")
            if (i == j) {
                somaDiagonalPrincipal += matriz[i][j]
            }
        }
        println()
    }

    println("\nSoma da Diagonal Principal: $somaDiagonalPrincipal")
}

// Questão 9 — Identificação de Zeros com Continue
fun questao9() {
    val matriz = arrayOf(
        intArrayOf(5, 0, 8),
        intArrayOf(0, 12, 0),
        intArrayOf(3, 7, 0)
    )
    var somaPositivos = 0

    for (linha in matriz) {
        for (valor in linha) {
            if (valor == 0) continue
            somaPositivos += valor
        }
    }

    println("Soma dos valores maiores que zero: $somaPositivos")
}

// Questão 10 — Boletim de Alunos (Matriz de Desempenho)
fun questao10() {
    val notasAlunos = Array(3) { DoubleArray(2) }
    notasAlunos[0] = doubleArrayOf(8.0, 7.5)
    notasAlunos[1] = doubleArrayOf(5.5, 6.0)
    notasAlunos[2] = doubleArrayOf(9.0, 9.5)

    var somaGeral = 0.0
    var totalNotas = 0

    for (aluno in notasAlunos.indices) {
        var somaAluno = 0.0
        for (nota in notasAlunos[aluno]) {
            somaAluno += nota
            somaGeral += nota
            totalNotas++
        }
        
        val mediaAluno = somaAluno / notasAlunos[aluno].size
        val status = if (mediaAluno >= 7.0) "Aprovado" else "Reprovado"
        println("Aluno ${aluno + 1} — Média: %.2f | Situação: $status".format(mediaAluno))
    }

    val mediaTurma = somaGeral / totalNotas
    println("\nMédia geral da turma: %.2f".format(mediaTurma))
}
