package etc; // 이 파일이 속한 패키지(폴더) 이름

import java.util.HashSet; // 중복을 허용하지 않는 해시 기반 집합(HashSet) 사용을 위해 불러옴
import java.util.Set; // Set 인터페이스 타입을 쓰기 위해 불러옴

public class IntegerToggleSet { // 파일 이름(IntegerToggleSet.java)과 같은 공개 클래스
    public int solution(int[] queries) { // 명령 배열(queries)을 받아 최종 남은 정수 개수(int)를 반환하는 메서드
        Set<Integer> s = new HashSet<>(); // 현재 S에 들어있는 정수들을 저장할 빈 집합 생성

        for (int n : queries) { // queries 배열의 숫자를 앞에서부터 하나씩 꺼내어 n에 담아 반복
            if (s.contains(n)) { // 집합 s에 n이 이미 들어있는지 확인
                s.remove(n); // 이미 있으면 삭제(토글: 제거)
            } else { // 집합 s에 n이 없는 경우
                s.add(n); // 없으면 추가(토글: 삽입)
            }
        }

        return s.size(); // 모든 명령 처리 후 s에 남아 있는 정수의 개수를 반환
    }

    public static void main(String[] args) { // 프로그램이 처음 실행되는 진입점
        IntegerToggleSet toggleSet = new IntegerToggleSet(); // IntegerToggleSet 객체 생성

        int[] ex1 = {0, 5, 17, 5, 1}; // 첫 번째 입출력 예시 배열
        System.out.println("ex1 = " + toggleSet.solution(ex1)); // ex1 실행 결과(3) 출력

        int[] ex2 = {1, 2, 1, 2}; // 두 번째 입출력 예시 배열
        System.out.println("ex2 = " + toggleSet.solution(ex2)); // ex2 실행 결과(0) 출력
    }
}