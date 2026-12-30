package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.HashSet; // 중복 제거용 HashSet 불러오기
import java.util.Set; // Set 인터페이스 불러오기

public class UniqueCharDiff { // 파일명(UniqueCharDiff.java)과 맞춘 공개 클래스
    public int solution(String str1, String str2) { // 두 문자열을 받아 대칭 차집합 크기를 반환
        Set<Character> set1 = new HashSet<>(); // str1 고유 문자 모음
        Set<Character> set2 = new HashSet<>(); // str2 고유 문자 모음

        for (char c : str1.toCharArray()) { // str1의 문자들을 set1에 추가
            set1.add(c);
        }
        for (char c : str2.toCharArray()) { // str2의 문자들을 set2에 추가
            set2.add(c);
        }

        Set<Character> onlyIn1 = new HashSet<>(set1); // set1 복사본 생성
        onlyIn1.removeAll(set2); // 공통 문자 제거(str1 전용)

        Set<Character> onlyIn2 = new HashSet<>(set2); // set2 복사본 생성
        onlyIn2.removeAll(set1); // 공통 문자 제거(str2 전용)

        onlyIn1.addAll(onlyIn2); // 두 집합의 합집합
        return onlyIn1.size(); // 최종 개수 반환
    }

    public static void main(String[] args) { // IDE에서 바로 실행하기 위한 진입점
        UniqueCharDiff solver = new UniqueCharDiff(); // 객체 생성

        System.out.println(solver.solution("aabcddd", "bbcdeee")); // 기대값: 2 ('a', 'e')
        System.out.println(solver.solution("aabbccdd", "ddccbbaa")); // 기대값: 0
    }
}