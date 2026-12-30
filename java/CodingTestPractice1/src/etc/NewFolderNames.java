package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // 배열을 예쁘게 출력하기 위해 불러옴
import java.util.HashMap; // (폴더 이름 -> 등장 횟수) 저장용 HashMap
import java.util.Map; // Map 인터페이스

public class NewFolderNames { // 파일명(NewFolderNames.java)과 맞춘 공개 클래스
    public String[] solution(String[] folder_names) { // 새 폴더 이름 배열을 만들어 반환
        Map<String, Integer> countMap = new HashMap<>(); // 이름별 생성 횟수 기록 맵
        String[] answer = new String[folder_names.length]; // 결과 배열 (입력과 같은 길이)

        for (int i = 0; i < folder_names.length; i++) { // 요청된 폴더 이름을 순서대로 처리
            String name = folder_names[i]; // 이번에 만들려는 폴더 이름

            if (!countMap.containsKey(name)) { // 처음 보는 이름인 경우
                answer[i] = name; // 이름 그대로 저장
                countMap.put(name, 1); // 1번 만들어졌다고 기록
            } else { // 이미 한 번 이상 만든 이름인 경우
                int count = countMap.get(name); // 이전까지 같은 이름으로 만든 개수(X)
                answer[i] = name + "_" + count; // "이름_X" 형태로 결과 저장
                countMap.put(name, count + 1); // 다음 중복을 위해 개수 +1 갱신
            }
        }

        return answer; // 완성된 폴더 이름 배열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        NewFolderNames solver = new NewFolderNames(); // 객체 생성

        String[] ex1 = {"bfs", "sort", "bruteforce", "hash", "bfs", "dfs", "sort", "sort"}; // 예시 1
        System.out.println("ex1 = " + Arrays.toString(solver.solution(ex1)));

        String[] ex2 = {"sp", "sp", "sp", "sp", "sp", "sp", "sp", "sp", "sp", "sp", "sp"}; // 예시 2
        System.out.println("ex2 = " + Arrays.toString(solver.solution(ex2)));
    }
}