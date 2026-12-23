package ch01

fun main() {
    val score = 85
//    val score = 50

    // ① 자바랑 똑같이 쓰는 if (문)
    if (score >= 60) {
        println("합격")
    } else {
        println("불합격")
    }

    // ② 값을 돌려주는 if (식)
    val result = if (score >= 60) "합격" else "불합격"
//    val result = if (score >= 60) "합격"
    println(result)

    val grade = when {
        score >= 90 -> "A"
        score >= 80 -> "B"
        score >= 70 -> "C"
        else -> "F"
    }
    println(grade)
}