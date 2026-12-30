package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.HashSet; // 중복을 제거해 주는 HashSet 불러오기
import java.util.Set; // Set 인터페이스 불러오기

public class CommonCharCount { // 파일 이름(CommonCharCount.java)과 맞춘 공개 클래스
    public int solution(String str1, String str2) { // 두 문자열을 받아 공통 문자 개수를 반환하는 메서드
        Set<Character> set1 = new HashSet<>(); // str1의 중복 없는 문자들을 담을 집합
        Set<Character> set2 = new HashSet<>(); // str2의 중복 없는 문자들을 담을 집합

        for (char c : str1.toCharArray()) { // str1을 문자 배열로 바꿔 한 글자씩 꺼내며 반복
            set1.add(c); // set1에 문자 추가 (이미 있는 문자는 자동으로 무시됨)
        }

        for (char c : str2.toCharArray()) { // str2를 문자 배열로 바꿔 한 글자씩 꺼내며 반복
            set2.add(c); // set2에 문자 추가 (이미 있는 문자는 자동으로 무시됨)
        }

        set1.retainAll(set2); // set1에서 set2에도 들어있는 '공통 문자'만 남기고 나머지는 모두 삭제 (교집합)

        return set1.size(); // 최종적으로 set1에 남아 있는 공통 문자의 개수를 반환
    }

    public static void main(String[] args) { // IDE에서 초록색 재생 버튼으로 실행하는 시작점
        CommonCharCount solver = new CommonCharCount(); // CommonCharCount 객체 생성

        System.out.println("ex1 = " + solver.solution("aabcddd", "bbcdeee")); // 기대값: 3 ('b', 'c', 'd')
        System.out.println("ex2 = " + solver.solution("aaa", "bbb"));         // 기대값: 0
    }
}