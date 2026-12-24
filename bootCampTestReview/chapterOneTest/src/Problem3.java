import java.util.Scanner;

public class Problem3 {
    /*
    ### 문제 3. [중] 가격 세 칸 (`PriceBoard`)

    **요구:** `PriceBoard`에서 길이 3인 `int[] prices`를 만듭니다. `for`로 세 번 `price?`를 묻고 `nextLine` + `parseInt`로 칸을 채웁니다. 채운 뒤 다시 `for`로 각 칸 숫자를 한 줄씩 출력하고, 합계를 `total=`로 한 줄 더 출력하세요. `i < prices.length`를 지키세요 (`i <= length` 금지).
    **완성 기준:** 입력 `4500` / `1000` / `2000`일 때 Run 창이 아래와 같습니다.
    ```
    price?
    4500
    price?
    1000
    price?
    2000
    4500
    1000
    2000
    total=7500
    ```
     */
    public static void main(String[] args) {
        int[] prices = new int[3];
        int total = 0;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < prices.length; i++) {
            System.out.println("price?");
            prices[i] = Integer.parseInt(sc.nextLine());
        }
        for (int price : prices) {
            System.out.println(price);
            total += price;
        }
        System.out.println("total=" + total);
    }
}
