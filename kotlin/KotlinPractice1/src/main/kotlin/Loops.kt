package ch01

fun main() {
    for (n in 1..3) {
        println("n=$n")
    }

    for (n in 1..<3) {
        println("미만 n=$n")
    }

    for (n in 3 downTo 1) {
        println("거꾸로 n=$n")
    }

    for (n in 1..5 step 2) {
        println("2칸씩 n=$n")
    }

    for (n in 1..5) {
        if (n == 3) continue
        println("continue n=$n")
    }

    for (n in 1..5) {
        if (n == 3) break
        println("break n=$n")
    }

}