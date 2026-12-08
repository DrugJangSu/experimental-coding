public class Ct175PasswordScore {
    public static void main(String[] args) {
        String[] p1 = {"PW", "pW", "MyPwSite", "ABCpwDEF", "ABC", "PassWord", "P W"};
        String[] p2 = {"abcP Wdef", "WP", "ABC pw", "pW ABC", "xyzPw", "pwxyz", "p w", "paw"};
        System.out.println(solution(p1));  // 1500
        System.out.println(solution(p2));  // 2000
    }

    static int solution(String[] passwords) {
        int answer = 0;
        for (String p : passwords) {
            String lower = p.toLowerCase();
            if (!lower.contains("pw")) {
                answer += 500;
            }
        }
        return answer;


    }
}