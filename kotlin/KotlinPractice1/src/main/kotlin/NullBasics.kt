package ch01

fun main() {
    // [준비] 칸 세 개 만들기
    val name: String = "kim"        // 필수 칸(String), 값 "kim"
    val nickname: String? = null    // 선택 칸(String?), 지금 비어 있음(null)
    val empty: String = ""          // 필수 칸, 값은 빈 글자 "" (비어 있는 게 아니라 '빈 글자'가 들어 있음)

    // [출력 1] 값 그대로 찍어 보기
    println(name)                   // kim
    println(nickname)               // null → 칸이 비어 있다는 표시
    println(empty)                  // (빈 줄) → 찍을 글자가 없어서 줄바꿈만 됨

    // [출력 2] 글자 수 세기 (.length)
    println(name.length)            // 3 → k, i, m
    println(empty.length)           // 0 → 빈 글자라 0글자

    // [실험] 컴파일러가 실행 전에 막아 준 줄
//    val wrong: String = null       // ❌ 필수 칸에는 null을 못 넣음
//    println(nickname.length)       // ❌ 비어 있을 수도 있는 칸에는 그냥 .length를 못 씀

    // ===== ?. = "있으면 해" =====
    // 칸이 채워져 있으면 뒤의 일을 하고, 비어 있으면 건너뛰고 결과도 null
    println(nickname?.length)       // null → 비어 있어서 안 셈 (프로그램은 안 터짐)

    val nickname2: String? = "lee"  // 선택 칸(String?), 이번엔 "lee"로 채워져 있음

    // (1) nickname2 채워져 있어? → 응 → .length 실행
    println(nickname2?.length)      // 3 → l, e, e
    // 말로 풀면: nickname2가 비어 있지 않으면 길이를 세고, 비어 있으면 null

    // ===== ?: = "없으면 이걸로" =====
    // 왼쪽이 비어 있으면 오른쪽 값, 채워져 있으면 왼쪽 값 그대로

    // (2) nickname 채워져 있어? → 아니, 비어 있음 → 오른쪽 "손님"
    println(nickname ?: "손님")      // 손님

    // (3) nickname2 채워져 있어? → 응 → 원래 값 "lee" 그대로
    println(nickname2 ?: "손님")     // lee

    // ===== ?. 와 ?: 이어 쓰기 (왼쪽부터 두 단계) =====

    // (4) ① nickname?.length → 비어 있어서 안 셈 → null
    //     ② null ?: 0       → 비어 있으니 오른쪽 → 0
    println(nickname?.length ?: 0)  // 0

    // (5) ① nickname2?.length → 채워져 있어서 셈 → 3
    //     ② 3 ?: 0          → 3은 비어 있지 않음 → 3 그대로
    println(nickname2?.length ?: 0) // 3
}