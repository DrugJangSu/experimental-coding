package ch01

fun main() {
    val loginId = "shop01"
    val page = 1

    println("작성자=" + loginId)
    println("작성자=$loginId")
    println("다음 페이지=${page + 1}")
    println("다음 페이지=$page + 1")
    println("글자 수=${loginId.length}")
    println("글자 수=$loginId.length") // 출력 : 글자 수=shop01.length
    // $는 바로 뒤에 붙은 이름 하나만 값으로 바꾸고, 나머지는 그냥 글자로 둔다.

    val price = 3000
    println("합계=${price * 2}")   // 합계 = 6000
    println("합계=$price * 2")     // 합계 = 3000 * 2
    println("가격=${price}원")      // 가격=3000원
//    println("가격=$price원") // Kotlin: Unresolved reference 'price원'.
}