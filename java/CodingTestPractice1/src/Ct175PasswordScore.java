/*
 * Ct175. 비밀번호 보안 점수 (역량 진단 평가 2회차 1번)
 *
 * [문제]
 * 비밀번호 배열 passwords가 주어진다.
 * 대소문자 구분 없이 "pw"가 연속으로 들어 있으면 보안 정책 위반이다.
 * 위반이 아닌 비밀번호 1개당 500점일 때, 총점을 return 하라.
 *
 * [예시]
 * {"PW","pW","MyPwSite","ABCpwDEF","ABC","PassWord","P W"} → 1500
 * {"abcP Wdef","WP","ABC pw","pW ABC","xyzPw","pwxyz","p w","paw"} → 2000
 *
 * [메모]
 * - 대소문자 상관없으면 처음에 toLowerCase()로 통째로 바꾸기 (받아서 담기!)
 * - contains("pw")는 딱 붙어 있는 것만 찾음 → "P W"는 위반 아님
 * - "아니면"은 앞에 ! 붙이기
 */

public class Ct175PasswordScore {
    public static void main(String[] args) {
        String[] p1 = {"PW", "pW", "MyPwSite", "ABCpwDEF", "ABC", "PassWord", "P W"};
        String[] p2 = {"abcP Wdef", "WP", "ABC pw", "pW ABC", "xyzPw", "pwxyz", "p w", "paw"};
        System.out.println(solution(p1));  // 1500
        System.out.println(solution(p2));  // 2000
    }

    static int solution(String[] passwords) {
        int answer = 0;
        for (String p : passwords) {
            String lower = p.toLowerCase();
            if (!lower.contains("pw")) {
                answer += 500;
            }
        }
        return answer;
    }
}