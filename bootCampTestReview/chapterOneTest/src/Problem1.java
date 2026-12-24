public class Problem1 {
    /*
    <교얀기준>
    ### 문제 1. [하] 카페 합계 (`CafeTotal`)

    **요구:**  `americano` 4500, `cookie` 2000, `water` 1000을 각각 `int` 상자에 넣고, 세 값을 더한 `total`을 만듭니다. Run 창에 각 가격 줄과 `total=` 한 줄을 출력하세요. 키보드 입력·`if`·배열은 쓰지 마세요.

    **완성 기준:** `CafeTotal`을 Run 하면 Run 창에 아래 네 줄이 **그대로** 보입니다.
    ```
    americano=4500
    cookie=2000
    water=1000
    total=7500
    ```
     */
    public static void main(String[] args) {
        int americano = 4500;
        int cookie = 2000;
        int water = 1000;

        int total = americano + cookie + water;

        System.out.println("americano=" + americano);
        System.out.println("cookie=" + cookie);
        System.out.println("water=" + water);
        System.out.println("totol=" + total);



    }



}
