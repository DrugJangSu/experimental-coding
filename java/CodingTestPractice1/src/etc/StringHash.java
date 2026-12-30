package etc; // 이 파일이 속한 패키지(폴더) 이름

public class StringHash { // 파일 이름(StringHash.java)과 같은 공개 클래스
    public int hash(int x, int m, String myStr) { // x, m, 문자열을 받아 해시 정수(int)를 돌려주는 메서드
        long hash = 0; // 계산 도중 숫자가 커져도 버티도록 큰 타입(long)으로 누적값 초기화

        for (int i = 0; i < myStr.length(); i++) { // 문자열의 첫 글자부터 끝 글자까지 한 글자씩 반복
            int value = myStr.charAt(i) - 'a' + 1; // 알파벳 소문자를 1~26 숫자로 변환 ('a'->1, 'b'->2 ...)
            hash = (hash * x + value) % m; // 기존 값에 x를 곱하고 현재 글자 값을 더한 뒤, m으로 나눈 나머지만 유지
        }

        return (int) hash; // 최종 나머지를 반환 타입(int)에 맞게 변환해 돌려줌
    }
}

class Main { // 같은 파일 안에 둔 실행용 클래스 (public은 한 파일에 하나만 가능)
    public static void main(String[] args) { // 프로그램이 처음 시작되는 진입점
        StringHash stringHash = new StringHash(); // StringHash 설계도로 실제 객체 생성
        int result = stringHash.hash(30, 1000, "abcd"); // 예시 값으로 hash 메서드 실행 후 결과 저장
        System.out.println("result = " + result); // 계산된 해시 값(894)을 화면에 출력
    }
}