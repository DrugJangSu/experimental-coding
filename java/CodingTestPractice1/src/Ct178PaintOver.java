/*
 * Ct178. 덧칠하기 (그리디, Lv.1)
 *
 * [문제]
 * 벽이 1번부터 n번까지 1미터짜리 구역으로 나뉘어 있다.
 * 롤러 길이는 m미터라서, 한 번 칠하면 연속된 m개 구역이 칠해진다. (벽 밖으로 나가면 안 됨)
 * 다시 칠해야 하는 구역 번호가 section에 오름차순으로 들어 있다.
 * section의 구역을 전부 칠하기 위한 롤러질의 최소 횟수를 return 하라.
 *
 * [예시]
 * n=8, m=4, section {2, 3, 6}    → 2   (2~5번, 6~9가 아니라 5~8번처럼 칠하면 2번)
 * n=5, m=4, section {1, 3}       → 1   (1~4번 한 번에)
 * n=4, m=1, section {1, 2, 3, 4} → 4
 *
 * [메모]
 *
 */
public class Ct178PaintOver {
    public static void main(String[] args) {
        System.out.println(solution(8, 4, new int[]{2, 3, 6}));      // 2
        System.out.println(solution(5, 4, new int[]{1, 3}));         // 1
        System.out.println(solution(4, 1, new int[]{1, 2, 3, 4}));   // 4
        System.out.println(solution(12, 4, new int[]{2, 3, 10}));   // 2
    }

    static int solution(int n, int m, int[] section) {
        int answer = 0;
        int paintedUntil = 0;              // 지금까지 칠한 가장 오른쪽 구역

        for (int s : section) {
            if (s > paintedUntil) {        // 아직 안 칠한 구역이면
                answer++;                  // 롤러 한 번 굴리고
                paintedUntil = s + m - 1;  // s부터 m칸 칠했으니 끝 번호 갱신
            }
        }
        return answer;
    }
}