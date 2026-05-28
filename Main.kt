fun main() {

    println(" Questão 1 ")
    val arr1 = intArrayOf(1, 3, 5, 7, 9, 11, 13, 15)
    val testes = intArrayOf(7, 1, 15, 6, 13)
    for (target in testes) {
        val idx = buscaBinaria(arr1, target, 0, arr1.size - 1)
        if (idx != -1) println("Valor $target encontrado no índice $idx")
        else           println("Valor $target não encontrado no vetor")
    }

    println(" Questão 2 ")
    val arr2 = intArrayOf(-1, -1, 1, 3, 8, 9)
    val idx2 = encontraIndiceIgualValor(arr2, 0, arr2.size - 1)
    if (idx2 != -1) println("A[$idx2] == $idx2")
    else            println("Nenhum índice i encontrado onde A[i] == i")

    println("\n Questão 3 ")
    val strings = listOf("FURB", "ABCDE", "A", "")
    for (s in strings) {
        println("\"$s\" -> \"${inverteString(s)}\"")
    }
}
