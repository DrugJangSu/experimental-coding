/*
 * Ct179. 문자열 내 p와 y의 개수 (프로그래머스 Lv.1 · 계획표 1번)
 * 링크: https://school.programmers.co.kr/learn/courses/30/lessons/12916?language=java
 *
 * [문제]
 * 대문자와 소문자가 섞인 문자열 s가 주어진다.
 * s에 들어 있는 'p'의 개수와 'y'의 개수를 비교해서 같으면 true, 다르면 false를 return 하라.
 * 개수를 셀 때 대문자와 소문자는 구별하지 않는다. ('P'도 p, 'Y'도 y로 센다)
 * p와 y가 하나도 없으면 개수가 둘 다 0으로 같으니 true다.
 * s의 길이는 50 이하이고, 알파벳으로만 이루어져 있다.
 *
 * [예시]
 * "pPoooyY" → true   (p 2개, y 2개)
 * "Pyy"     → false  (p 1개, y 2개)
 *
 * [메모]
 *
 */
public class Ct179CountPY {
    public static void main(String[] args) {
        System.out.println(solution("pPoooyY"));  // true
        System.out.println(solution("Pyy"));      // false
        System.out.println(solution("abc"));      // true (둘 다 0개)
    }

    static boolean solution(String s) {
        // 여기에 작성
        int pCount = 0;
        int yCount = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'p' || s.charAt(i) == 'P') {
                pCount++;
            }
            if (s.charAt(i) == 'y' || s.charAt(i) == 'Y') {
                yCount++;
            }
        }
        if (pCount == yCount) {
            return true;
        }
        return false;

    }
}