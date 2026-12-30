package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // 2차원 배열을 예쁘게 출력하기 위해 불러옴
import java.util.Map; // Map, Map.Entry 인터페이스 불러오기
import java.util.TreeMap; // 키(sum)를 자동으로 오름차순 정렬해 주는 Map 구현체

public class DigitSumClassifier { // 파일명(DigitSumClassifier.java)과 맞춘 공개 클래스
    public int[][] solution(int[] arr) { // [sum, cnt] 쌍을 sum 오름차순으로 담은 2차원 배열 반환
        Map<Integer, Integer> sumCount = new TreeMap<>(); // (자릿수 합 -> 개수) 장부 (자동 정렬됨)

        for (int num : arr) { // 배열의 숫자를 하나씩 꺼냄
            int sum = 0; // 현재 숫자의 자릿수 합 누적 변수
            int temp = num; // 원본 num을 해치지 않기 위해 복사본 사용

            while (temp > 0) { // 자릿수가 남아 있는 동안 반복
                sum += temp % 10; // 마지막 한 자리 숫자를 더해 누적
                temp /= 10; // 마지막 한 자리 제거
            }

            sumCount.put(sum, sumCount.getOrDefault(sum, 0) + 1); // 해당 sum의 개수 +1
        }

        int[][] answer = new int[sumCount.size()][2]; // [sum, cnt]를 담을 2차원 배열 생성
        int idx = 0; // 결과 배열에 채워 넣을 행 인덱스

        for (Map.Entry<Integer, Integer> entry : sumCount.entrySet()) { // 오름차순 순서대로 꺼냄
            answer[idx][0] = entry.getKey(); // sum 저장
            answer[idx][1] = entry.getValue(); // cnt 저장
            idx++; // 다음 행으로 이동
        }

        return answer; // 완성된 2차원 배열 반환
    }

    public static void main(String[] args) { // IDE에서 바로 실행하기 위한 진입점
        DigitSumClassifier solver = new DigitSumClassifier(); // 객체 생성

        int[] ex1 = {11, 15, 20, 24, 31}; // 입출력 예 #1
        System.out.println("result = " + Arrays.deepToString(solver.solution(ex1))); // [[2, 2], [4, 1], [6, 2]]
    }
}