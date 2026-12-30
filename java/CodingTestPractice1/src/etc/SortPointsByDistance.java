package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // Arrays.sort()와 Arrays.deepToString()을 쓰기 위해 불러옴

public class SortPointsByDistance { // 파일명(SortPointsByDistance.java)과 맞춘 공개 클래스
    public int[][] solution(int x0, int y0, int[][] points) { // 기준점 (x0, y0) 기준 정렬된 points 반환
        Arrays.sort(points, (p1, p2) -> { // 두 점 p1, p2를 비교하는 커스텀 기준(람다)
            long dx1 = (long) p1[0] - x0; // p1의 x 차이
            long dy1 = (long) p1[1] - y0; // p1의 y 차이
            long distSq1 = dx1 * dx1 + dy1 * dy1; // p1과 기준점 사이 거리의 제곱

            long dx2 = (long) p2[0] - x0; // p2의 x 차이
            long dy2 = (long) p2[1] - y0; // p2의 y 차이
            long distSq2 = dx2 * dx2 + dy2 * dy2; // p2과 기준점 사이 거리의 제곱

            if (distSq1 != distSq2) { // 거리가 다르면
                return Long.compare(distSq1, distSq2); // 가까운 점이 먼저 오도록 비교
            }
            if (p1[0] != p2[0]) { // 거리가 같고 x좌표가 다르면
                return Integer.compare(p1[0], p2[0]); // x좌표가 작은 점이 먼저 오도록 비교
            }
            return Integer.compare(p1[1], p2[1]); // x좌표까지 같으면 y좌표가 작은 점이 먼저
        });

        return points; // 정렬된 2차원 배열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        SortPointsByDistance solver = new SortPointsByDistance(); // 객체 생성

        int[][] ex1 = {{0, 2}, {-3, 4}, {-3, 0}}; // 입출력 예 #1
        System.out.println("ex1 = " + Arrays.deepToString(solver.solution(0, 0, ex1)));
        // 기대값: [[0, 2], [-3, 0], [-3, 4]]

        int[][] ex2 = {{0, -1}, {2, 0}, {0, 6}, {1, 3}, {0, 0}}; // 입출력 예 #2
        System.out.println("ex2 = " + Arrays.deepToString(solver.solution(1, 3, ex2)));
        // 기대값: [[1, 3], [0, 0], [0, 6], [2, 0], [0, -1]]
    }
}