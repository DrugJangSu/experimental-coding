package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.HashSet; // 중복 제거 및 빠른 포함 여부 검사를 위한 HashSet 불러오기
import java.util.Set; // Set 인터페이스 불러오기

public class MexCalculator { // 파일명(MexCalculator.java)과 맞춘 공개 클래스
    public int solution(int[] arr) { // 배열 arr의 MEX 값을 계산해 반환하는 메서드
        Set<Integer> set = new HashSet<>(); // arr의 원소를 담을 집합 생성

        for (int n : arr) { // arr을 한 번 순회하며 모든 값을 set에 추가 (중복은 자동 무시)
            set.add(n);
        }

        int mex = 0; // 검사 시작값 (0 이상의 정수 중 최솟값)
        while (set.contains(mex)) { // set에 mex가 존재하면 다음 정수로 넘어감
            mex++; // 검사 대상 1 증가
        }

        return mex; // set에 없는 가장 작은 0 이상의 정수 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        MexCalculator solver = new MexCalculator(); // MexCalculator 객체 생성

        int[] ex1 = {0, 1, 2, 4, 4, 2}; // 첫 번째 입출력 예시
        System.out.println("ex1 = " + solver.solution(ex1)); // 기대값: 3

        int[] ex2 = {1, 1, 2, 3, 4, 5}; // 두 번째 입출력 예시
        System.out.println("ex2 = " + solver.solution(ex2)); // 기대값: 0
    }
}