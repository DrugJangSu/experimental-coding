package ch01

fun main() {
    val count = 20                    // Int
    val limit: Long = count.toLong()  // Int → Long으로 직접 바꾸기
    val fromLiteral: Long = 20        // 숫자를 바로 쓰면 Long으로 읽어 줌

    println(limit)
    println(fromLiteral)

    println(5 / 2)               // Int끼리 나누기
    println(5.toDouble() / 2)    // 하나를 Double로 바꾸고 나누기
    println(5 % 2)               // 나머지
//    val wrong: Long = count // Kotlin: Initializer type mismatch: expected 'Long', actual 'Int'.
}