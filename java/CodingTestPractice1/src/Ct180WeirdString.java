/*
 * Ct180. 이상한 문자 만들기 (프로그래머스 Lv.1 · 계획표 2번)
 * 링크: https://school.programmers.co.kr/learn/courses/30/lessons/12930?language=java
 *
 * [문제]
 * 문자열 s는 단어 한 개 이상으로 이루어져 있고, 단어 사이는 공백으로 나뉜다. (공백이 여러 개일 수도 있다)
 * 각 단어에서 짝수 번째 글자는 대문자로, 홀수 번째 글자는 소문자로 바꾼 문자열을 return 하라.
 * 순서는 단어마다 따로 센다. 단어의 첫 글자는 0번째, 즉 짝수 번째다.
 * 공백은 그대로 둔다.
 *
 * [예시]
 * "try hello world" → "TrY HeLlO WoRlD"
 *   try   → T(0) r(1) Y(2)
 *   hello → H(0) e(1) L(2) l(3) O(4)   ← 새 단어라서 다시 0부터
 *
 * [메모]
 *
 */
public class Ct180WeirdString {
    public static void main(String[] args) {
        System.out.println(solution("try hello world"));  // TrY HeLlO WoRlD
        System.out.println(solution("TRY"));              // TrY
        System.out.println(solution("a  bc"));            // A  Bc  (공백 2개 그대로)
    }

    static String solution(String s) {
        // 여기에 작성
        String answer = "";
        int idx = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == ' ') {
                idx = 0;
            } else {
                if (idx % 2 == 0) {
                    c = Character.toUpperCase(c);
                } else {
                    c = Character.toLowerCase(c);
                }
                idx++;
            }
            answer += c;
        }
        return answer;
    }
}