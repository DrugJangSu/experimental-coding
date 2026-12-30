package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // 배열을 예쁘게 출력하기 위해 불러옴

public class MergeSortedArrays { // 파일명(MergeSortedArrays.java)과 맞춘 공개 클래스
    public int[] solution(int[] arr1, int[] arr2) { // 정렬된 두 배열을 합쳐 정렬된 배열로 반환
        int[] answer = new int[arr1.length + arr2.length]; // 두 배열 길이를 합친 결과 배열
        int i = 0; // arr1의 현재 위치
        int j = 0; // arr2의 현재 위치
        int k = 0; // answer에 채워 넣을 현재 위치

        while (i < arr1.length && j < arr2.length) { // 양쪽 배열에 비교할 원소가 모두 남아 있으면 반복
            if (arr1[i] <= arr2[j]) { // arr1 쪽이 더 작거나 같으면
                answer[k++] = arr1[i++]; // arr1 값을 넣고 k, i 각각 1 증가
            } else { // arr2 쪽이 더 작으면
                answer[k++] = arr2[j++]; // arr2 값을 넣고 k, j 각각 1 증가
            }
        }

        while (i < arr1.length) { // arr2가 먼저 끝나고 arr1에 남은 원소가 있다면
            answer[k++] = arr1[i++]; // 남은 원소들을 순서대로 그대로 붙임
        }

        while (j < arr2.length) { // arr1이 먼저 끝나고 arr2에 남은 원소가 있다면
            answer[k++] = arr2[j++]; // 남은 원소들을 순서대로 그대로 붙임
        }

        return answer; // 합쳐지고 정렬된 최종 배열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        MergeSortedArrays solver = new MergeSortedArrays(); // 객체 생성

        System.out.println("ex1 = " + Arrays.toString(
                solver.solution(new int[]{5, 8, 17, 22}, new int[]{6, 7, 11, 15}))); // [5, 6, 7, 8, 11, 15, 17, 22]

        System.out.println("ex2 = " + Arrays.toString(
                solver.solution(new int[]{5, 5, 33}, new int[]{5, 5, 5}))); // [5, 5, 5, 5, 5, 33]

        System.out.println("ex3 = " + Arrays.toString(
                solver.solution(new int[]{497, 2039, 3885}, new int[]{26, 49}))); // [26, 49, 497, 2039, 3885]
    }
}