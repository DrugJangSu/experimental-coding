package ch01

fun main() {
    val name: String = "kim"
    val nickname: String? = null // ?가 있어서 null 가능
    val empty: String = "" // 빈 문자열 (null 아님!)

    println(name)
    println(nickname)
    println(empty)

    println(name.length)
    println(empty.length)

//    val wrong: String = null
//    println(nickname.length)
}