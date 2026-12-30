package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // Arrays.sort()와 Arrays.toString()을 쓰기 위해 불러옴

public class ArrayMultiply { // 파일명(ArrayMultiply.java)과 맞춘 공개 클래스
    public int[] solution(int[] a, int[] b) { // 두 배열의 연산 결과 배열을 반환
        int n = a.length; // 배열의 길이(N) 저장
        int[] answer = new int[n]; // 결과를 담을 배열 생성

        Arrays.sort(a); // a를 작은 순서대로(오름차순) 정렬
        Arrays.sort(b); // b도 작은 순서대로(오름차순) 정렬

        for (int i = 0; i < n; i++) { // 0부터 N-1까지 반복
            answer[i] = a[i] * b[n - 1 - i]; // a는 앞에서부터, b는 뒤에서부터 꺼내 곱함
        }

        return answer; // 완성된 배열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        ArrayMultiply solver = new ArrayMultiply(); // 객체 생성

        int[] a1 = {19, 6, 2, 18, 3}; // 입출력 예 #1
        int[] b1 = {7, 10, 8, 2, 15};
        System.out.println("ex1 = " + Arrays.toString(solver.solution(a1, b1))); // [30, 30, 48, 126, 38]

        int[] a2 = {40000}; // 입출력 예 #2
        int[] b2 = {40000};
        System.out.println("ex2 = " + Arrays.toString(solver.solution(a2, b2))); // [1600000000]
    }
}