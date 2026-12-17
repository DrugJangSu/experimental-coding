package ch01

fun main() {
    val loginId: String = "shop01"
    var page = 0
    val postId = 10L
    val enabled = true

    println(loginId)
    println(page)

    page = 1
    println(page)

    println(postId)
    println(enabled)
//    loginId = "shop02" // Kotlin: 'val' cannot be reassigned.
//    page = "2" // Kotlin: Assignment type mismatch: actual type is 'String', but 'Int' was expected.

//    println("코틀린")
//    print("코틀린\n")

}