import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * Ct177. 투표 세기
 *
 * [문제]
 * 후보 이름 배열 candidates와, 사람들이 쓴 투표 용지 배열 votes가 주어진다.
 * 후보마다 표를 몇 개 받았는지 candidates 순서대로 배열에 담아 return 하라.
 * votes에는 후보가 아닌 이름이 섞여 있을 수 있고, 표를 하나도 못 받은 후보는 0이다.
 *
 * [예시]
 * candidates {"jong","min","han"}, votes {"min","jong","min","min","han"} → [1, 3, 1]
 * candidates {"a","b","c"}, votes {"b","b","x"} → [0, 2, 0]
 *
 * [메모]
 *
 */
public class Ct177CountVotes {
    public static void main(String[] args) {
        String[] c1 = {"jong", "min", "han"};
        String[] v1 = {"min", "jong", "min", "min", "han"};
        System.out.println(Arrays.toString(solution(c1, v1)));  // [1, 3, 1]

        String[] c2 = {"a", "b", "c"};
        String[] v2 = {"b", "b", "x"};
        System.out.println(Arrays.toString(solution(c2, v2)));  // [0, 2, 0]
    }

    static int[] solution(String[] candidates, String[] votes) {
        // 여기에 작성
        Map<String, Integer> count = new HashMap<>();
        for (String v : votes) {
            count.put(v, count.getOrDefault(v, 0) + 1);
        }

        int[] answer = new int[candidates.length];
        for (int i = 0; i < candidates.length; i++) {
            answer[i] = count.getOrDefault(candidates[i], 0);
        }
        return answer;
    }
}