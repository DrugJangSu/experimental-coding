/*
### 문제 5. [상] 키오스크 한 판 (`KioskRound`)

**요구:** `KioskRound` 하나로 아래를 **이어서** 구현합니다.

1. `HashMap`에 메뉴 가격을 미리 넣습니다. `americano`→4500, `kimbap`→4000, `water`→1000. (값은 `Integer`(int를 감싼 타입)로 두면 `put("americano", 4500)`처럼 숫자를 바로 넣을 수 있습니다.)
2. `while`로 주문을 받습니다. `menu?` 다음에 `done`이면 주문 루프를 끝냅니다.
3. 맵에 없는 메뉴면 `unknown`만 출력하고 **수량은 묻지 않습니다.**
4. 있는 메뉴면 `qty?`를 묻고 `parseInt`로 수량을 받아 `line = 단가 * 수량`을 구한 뒤 `line=`을 출력하고, 합계 상자에 더합니다.
5. 주문이 끝나면 `total=`을 출력합니다.
6. `pay?`로 낸 돈을 받아 `change = pay - total`을 구합니다. 부족하면 `short`, 아니면 `change=`를 출력합니다.

`nextInt`·람다·스트림은 쓰지 마세요.

**완성 기준:** 아래 입력 순서대로 Run 했을 때 출력이 **일치**해야 합니다.

입력: `americano` → `2` → `cookie` → `water` → `1` → `done` → `15000`

menu?
americano
qty?
2
line=9000
menu?
cookie
unknown
menu?
water
qty?
1
line=1000
menu?
done
total=10000
pay?
15000
change=5000
 */

import java.util.HashMap;
import java.util.Scanner;

public class Problem5 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        map.put("americano", 4500);
        map.put("kimbap", 4000);
        map.put("water", 1000);
        boolean order = true;
        int total = 0;

        while (order) {
            System.out.println("menu?");
            String input = sc.nextLine();
            if (input.equals("done")) {
                order = false;
            } else if (map.containsKey(input)) {
                System.out.println("qty?");
                int qty = Integer.parseInt(sc.nextLine());
                int line = map.get(input) * qty;
                System.out.println("line=" + line);
                total += line;
            } else {
                System.out.println("unknown");
            }
        }
        System.out.println("total=" + total);
        System.out.println("pay?");
        int pay = Integer.parseInt(sc.nextLine());
        int change = pay - total;
        if (change >= 0) {
            System.out.println("change=" + change);
        } else {
            System.out.println("short");
        }
    }
}
