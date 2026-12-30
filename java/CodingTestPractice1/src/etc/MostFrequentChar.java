package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.HashSet; // 한 문자열 내 중복 문자 제거용 HashSet 불러오기
import java.util.Set; // Set 인터페이스 불러오기

public class MostFrequentChar { // 파일명(MostFrequentChar.java)과 맞춘 공개 클래스
    public String solution(String[] strs) { // 가장 많이 등장한 알파벳들을 사전순 문자열로 반환
        int[] count = new int[26]; // 알파벳 소문자 26개('a'~'z')별 등장 문자열 개수 배열

        for (String s : strs) { // 문자열 배열을 하나씩 순회
            Set<Character> seen = new HashSet<>(); // 현재 문자열 s에 등장한 고유 문자 집합

            for (int i = 0; i < s.length(); i++) { // s의 문자를 하나씩 꺼내 seen에 추가
                seen.add(s.charAt(i)); // "bbbbbb"여도 'b'는 1개만 남음
            }

            for (char c : seen) { // 현재 문자열에 등장한 알파벳마다 전체 횟수 1 증가
                count[c - 'a']++; // 'a'->0, 'b'->1, ... 'z'->25
            }
        }

        int maxCount = 0; // 최댓값 기록용 변수
        for (int c : count) { // 26개 알파벳 중 가장 큰 등장 횟수 찾기
            if (c > maxCount) {
                maxCount = c;
            }
        }

        StringBuilder answer = new StringBuilder(); // 결과 문자열을 효율적으로 조립하기 위한 객체
        for (int i = 0; i < 26; i++) { // 'a'부터 'z' 순서대로 검사하므로 별도 정렬이 필요 없음
            if (count[i] == maxCount) { // 최댓값과 같은 알파벳이면
                answer.append((char) ('a' + i)); // 인덱스를 다시 문자로 바꿔 추가
            }
        }

        return answer.toString(); // 완성된 문자열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        MostFrequentChar solver = new MostFrequentChar(); // 객체 생성

        String[] ex1 = {"abcd", "acd", "aaa", "bbbbbb"}; // 첫 번째 입출력 예시
        System.out.println("ex1 = " + solver.solution(ex1)); // 기대값: "a"

        String[] ex2 = {"aaa", "bbb", "abbc"}; // 두 번째 입출력 예시
        System.out.println("ex2 = " + solver.solution(ex2)); // 기대값: "ab"
    }
}