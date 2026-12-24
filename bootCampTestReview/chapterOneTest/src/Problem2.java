import java.util.Scanner;

public class Problem2 {
    /*
    ### 문제 2. [하] 거스름돈 검사 (`ChangeCheck`)

    **요구:** ``price?`와 `pay?`를 안내한 뒤, 각각 `nextLine`으로 받고 `Integer.parseInt`로 `int`로 바꿉니다. `change = pay - price`를 구한 뒤, 부족하면(`change < 0`) `short`만, 아니면 `change=`와 숫자를 출력하세요. `nextInt`는 쓰지 마세요.

    **완성 기준:** 아래 두 경로를 각각 Run 해 확인합니다.

    경로 A (충분) — 입력 `4500` / `10000`일 때:

    ```
    price?
    4500
    pay?
    10000
    change=5500
    ```

    경로 B (부족) — 입력 `4500` / `3000`일 때:

    ```
    price?
    4500
    pay?
    3000
    short
    ```
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("price?");
        int price = Integer.parseInt(sc.nextLine());
        System.out.println("pay?");
        int pay = Integer.parseInt(sc.nextLine());
        if (pay >= price) {
            System.out.println("change=" + (pay - price));
        } else {
            System.out.println("short");
        }

    }


}
