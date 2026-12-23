package ch01

// ① 기본 모양: fun 이름(받을 값: 타입): 돌려줄 타입 { return 결과 }
// 자바: int add(int a, int b) { return a + b; }
fun add(a: Int, b: Int): Int {
    return a + b
}

// ② 한 줄이면 = 로 줄여 쓰기 (중괄호와 return 없음)
fun double(n: Int): Int = n * 2

// ③ when으로 값 고르기 (교안 statusText)
fun statusText(status: Int): String = when (status) {
    200 -> "조회 성공"
    404 -> "게시글 없음"
    else -> "기타 응답"
}

// ④ 돌려줄 게 없는 함수 (자바 void, 코틀린은 그냥 생략)
fun greet(name: String) {
    println("안녕, $name")
}

fun main() {
    println(add(2, 3))          // 5
    println(double(4))          // 8
    println(statusText(200))    // 조회 성공
    println(statusText(404))    // 게시글 없음
    println(statusText(500))    // 기타 응답
    greet("kim")        // 안녕, kim
}