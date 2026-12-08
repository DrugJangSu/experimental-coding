import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * Ct176. 사진 점수
 *
 * [문제]
 * names[i]의 점수는 scores[i]이다. (같은 칸끼리 짝)
 * photos는 사진들이고, photos[i]에는 i번째 사진에 찍힌 사람 이름들이 들어 있다.
 * 사진 점수 = 그 사진에 찍힌 사람들의 점수 합.
 * names에 없는 사람은 0점이고, 같은 사람이 두 번 찍히면 두 번 더한다.
 * 사진마다 점수를 배열에 담아 return 하라.
 *
 * [예시]
 * names {"jong","min","han"}, scores {5,10,3},
 * photos {{"jong","min"}, {"han","kim","jong"}, {"kim"}}  → [15, 8, 0]
 * names {"a","b"}, scores {1,2}, photos {{"a","a","b"}, {"c"}} → [4, 0]
 *
 * [메모]
 *
 */
public class Ct176PhotoScore {
    public static void main(String[] args) {
        String[] names1 = {"jong", "min", "han"};
        int[] scores1 = {5, 10, 3};
        String[][] photos1 = {{"jong", "min"}, {"han", "kim", "jong"}, {"kim"}};
        System.out.println(Arrays.toString(solution(names1, scores1, photos1)));  // [15, 8, 0]

        String[] names2 = {"a", "b"};
        int[] scores2 = {1, 2};
        String[][] photos2 = {{"a", "a", "b"}, {"c"}};
        System.out.println(Arrays.toString(solution(names2, scores2, photos2)));  // [4, 0]
    }

    static int[] solution(String[] names, int[] scores, String[][] photos) {
        // 여기에 작성
        HashMap<String, Integer> map = new HashMap<>();
        for (int i = 0; i < names.length; i++) {
            map.put(names[i], scores[i]);
        }

        int [] answer = new int[photos.length];
        for (int i = 0; i < photos.length; i++) {
            for (String name : photos[i]) {
                answer[i] += map.getOrDefault(name, 0);
            }
        }
        return answer;

    }
}