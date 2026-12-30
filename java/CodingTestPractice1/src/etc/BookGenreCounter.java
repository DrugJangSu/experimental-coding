package etc; // src/etc 폴더에 저장할 때 쓰는 패키지 선언

import java.util.Arrays; // 배열을 출력하기 위해 불러옴
import java.util.HashMap; // (장르 이름 -> 책 개수) 저장용 HashMap
import java.util.Map; // Map 인터페이스

public class BookGenreCounter { // 파일명(BookGenreCounter.java)과 맞춘 공개 클래스
    public int[] solution(String[][] genres, String[] queries) { // 질문 순서대로 장르별 책 개수 반환
        Map<String, Integer> genreCount = new HashMap<>(); // 장르별 누적 개수를 기록할 맵

        for (String[] bookGenres : genres) { // 각 책의 장르 목록을 하나씩 꺼냄
            for (String genre : bookGenres) { // 책에 적힌 장르(최대 3개)를 순회
                if (!genre.equals("-")) { // "-"는 빈 슬롯이므로 카운트하지 않음
                    genreCount.put(genre, genreCount.getOrDefault(genre, 0) + 1); // 기존 개수 + 1 저장
                }
            }
        }

        int[] answer = new int[queries.length]; // queries 길이와 같은 결과 배열 생성
        for (int i = 0; i < queries.length; i++) { // 각 질문 장르에 대해
            answer[i] = genreCount.getOrDefault(queries[i], 0); // 기록된 개수를 넣고, 없으면 0
        }

        return answer; // 완성된 결과 배열 반환
    }

    public static void main(String[] args) { // IDE에서 실행하기 위한 진입점
        BookGenreCounter solver = new BookGenreCounter(); // 객체 생성

        String[][] genres = { // 입출력 예 2차원 배열
                {"horror", "drama", "SF"},
                {"horror", "detective", "suspense"},
                {"SF", "fantasy", "-"}
        };
        String[] queries = {"SF", "drama", "fantasy", "romance"}; // 질문 배열

        System.out.println("result = " + Arrays.toString(solver.solution(genres, queries))); // [2, 1, 1, 0]
    }
}