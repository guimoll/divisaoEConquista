// questao 1
fun buscaBinaria(arr: IntArray, target: Int, low: Int, high: Int): Int {
    if (low > high) return -1
    val mid = low + (high - low) / 2
    return when {
        arr[mid] == target -> mid
        arr[mid] > target  -> buscaBinaria(arr, target, low, mid - 1)
        else               -> buscaBinaria(arr, target, mid + 1, high)
    }
}

// questao 2
fun encontraIndiceIgualValor(arr: IntArray, low: Int, high: Int): Int {
    if (low > high) return -1
    val mid = low + (high - low) / 2
    return when {
        arr[mid] == mid -> mid
        arr[mid] > mid  -> encontraIndiceIgualValor(arr, low, mid - 1)
        else            -> encontraIndiceIgualValor(arr, mid + 1, high)
    }
}

// Questão 3
fun inverteString(s: String): String {
    if (s.length <= 1) return s
    val mid = s.length / 2
    val esquerda = inverteString(s.substring(0, mid))
    val direita  = inverteString(s.substring(mid))
    return direita + esquerda
}
