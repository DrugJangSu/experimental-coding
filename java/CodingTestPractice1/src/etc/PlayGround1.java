package etc;
import com.sun.security.jgss.GSSUtil;

import java.util.*;

public class PlayGround1 {
    public static void main(String[] args) {
        /// 문자열 내장 메서드
        // equals
//        String a = "hello";
//        String b = "java";
//        String c = "hello";
//        System.out.println(a.equals(b));
//        System.out.println(a.equals(c));
//
//        String a = "hello";
//        String b = new String("hello");
//        System.out.println(a.equals(b));
//        System.out.println(a == b);

        // indexOf
//        String a = "Hello Java";
//        System.out.println(a.indexOf("Java"));

        // contains
//        String a = "Hello Java";
//        System.out.println(a.contains("Java"));
//        System.out.println(a.contains("Hello"));
//        System.out.println(a.contains("Python"));

        // charAt
//        String a = "Hello Java";
//        System.out.println(a.charAt(6));
//        System.out.println(a.charAt(5));
//        System.out.println(a.charAt(4));
//        System.out.println(a.charAt(10)); // error

        // replaceAll
//        String a = "Hello Java";
//        System.out.println(a.replaceAll("Java", "World"));
//        System.out.println(a.replaceAll("Java", "Python"));
//        System.out.println(a.replaceAll("Hello", "GoodBye"));

        // substring
//        String a = "Hello Java";
//        System.out.println(a.substring(0, 4));
//        System.out.println(a.substring(0, 5));
//        System.out.println(a.substring(2, 6));

        // toUpperCase
//        String a = "Hello Java";
//        System.out.println(a.toUpperCase());
//        System.out.println(a.toLowerCase());

        // split
//        String a = "a:b:c:d";
//        String[] result = a.split(":");
//        System.out.println(Arrays.toString(result));

//        String b = "a b c d";
//        String[] result2 = b.split(" ");
//        System.out.println(Arrays.toString(result2));

        // String.format
//        System.out.println(String.format("I eat %d apples.", 3));
//        System.out.println(String.format("I eat %d apples.", 10));
//
//        System.out.println(String.format("I eat %s apples.", "five"));
//        System.out.println(String.format("I eat %s apples.", "ten"));
//
//        int number = 3;
//        System.out.println(String.format("I eat %d apples.", number));
//
//        int number2 = 10;
//        String day = "three";
//        System.out.println(String.format("I ate %d apples. So I was sick for %s days.", number2, day));
//        System.out.println(String.format("I was sick for %s days. It's because I ate %d apples", day, number));
//
//        System.out.println(String.format("I have %s apples", 3));
//        System.out.println(String.format("I have %s apples", 3.234));

//        System.out.println(String.format("%10s", "hi."));
//        System.out.println(String.format("%-10sjane.", "hi"));
//        System.out.println(String.format("%.4f", 3.42134234));
//        System.out.println(String.format("%10.4f", 3.42134234));
//        System.out.println(String.format("%10.4f", 354.42134234));
//        System.out.println(String.format("%3.4f", 354.42134234));
//        System.out.println(String.format("%3f", 354.42134234));
//        System.out.println(String.format("%5f", 354.42134234));
//
//        System.out.printf("I eat %d apples.", 3);
//        System.out.printf("I eat %d bananas.", 5);

        // StringBuffer
//        StringBuffer sb = new StringBuffer();
//        sb.append("hello");
//        sb.append(" ");
//        sb.append("jump to java");
//        String result = sb.toString();
//        System.out.println(result);
//
//        String result2 = "";
//        result2 += "hello";
//        result2 += " ";
//        result2 += "jump to java";
//        System.out.println(result2);

        // insert
//        StringBuffer sb2 = new StringBuffer();
//        sb2.append(" jump to java");
//        sb2.insert(0, "hello");
//        System.out.println(sb2.toString());

        // substring
//        StringBuffer sb3 = new StringBuffer();
//        sb3.append("Hello jump to java");
//        System.out.println(sb3.substring(0, 4));



//        int[] odds = {1, 3, 5, 7, 9};
//        String[] weeks = {"월", "화", "수", "목", "금", "토", "일"};
//        System.out.println(weeks[3]);

//        for (int i = 0; i < weeks.length; i++) {
//            System.out.println(weeks[i]);
//        }

//        System.out.println(weeks[7]); // ArrayIndexOutOfBoundsException
//        System.out.println(weeks[6]);
//      //get
//        ArrayList pitches = new ArrayList();
//        pitches.add("138");
//        pitches.add("129");
//        pitches.add("142");
//        System.out.println(pitches.get(1));
//        System.out.println(pitches.get(2));
//
//        //size
//        System.out.println(pitches.size());
//
//        //contains
//        System.out.println(pitches.contains("142"));
//
//        //remove
//        System.out.println(pitches.remove("129"));
//        System.out.println(pitches.remove(0));
//
//        ArrayList pitches = new ArrayList();
//        pitches.add("138");
//        pitches.add("129");
//
//        String one = (String) pitches.get(0);
//        String two = (String) pitches.get(1);

//        ArrayList<String> pitches = new ArrayList<>();
//        pitches.add("138");
//        pitches.add("129");
//
//        String one = pitches.get(0);
//        String two = pitches.get(1);

//        String[] data = {"138", "129", "142"};
//        ArrayList<String> pitches = new ArrayList<>(Arrays.asList(data));
//        System.out.println(pitches);
//        String result = "";
//        for (int i = 0; i < pitches.size(); i++) {
//            result += pitches.get(i);
//            result += ",";
//        }
//        result = result.substring(0, result.length() -1);
//        System.out.println(result);

//        ArrayList<String> pitches = new ArrayList<>(Arrays.asList("138", "129", "142"));
//        String result = "";
//        for (int i = 0; i < pitches.size(); i++) {
//            result += pitches.get(i);
//            result += ",";
//        }
//        result = result.substring(0, result.length() -1);
//        System.out.println(result);
//
//        String result = String.join(",", pitches);
//        System.out.println(result);

//        ArrayList<String> pitches = new ArrayList<>(Arrays.asList("138", "129", "142"));
//        pitches.sort(Comparator.naturalOrder());
//        System.out.println(pitches);

//        Collections.sort(pitches);                    // 예전부터 쓰던 방법
//        pitches.sort(null);                           // null = 기본 순서
//        pitches.sort(Comparator.naturalOrder());      // 기본 순서라고 이름으로 적음

//        pitches.sort(Comparator.naturalOrder());   // 작은 것부터
//        pitches.sort(Comparator.reverseOrder());   // 큰 것부터
//        posts.sort(Comparator.comparing(Post::getTitle));  // 글을 제목 기준으로


//        HashMap<String, String> map = new HashMap<>();
//        map.put("people", "사람");
//        map.put("baseball", "야구");
//        System.out.println(map.get("people"));
//        System.out.println(map.containsKey("people")); // true

//        System.out.println(map.size());
//        System.out.println(map.remove("baseball"));
//        System.out.println(map.containsKey("baseball")); // false
//        System.out.println(map.size());

//        System.out.println(map.keySet());
//        System.out.println(map.values());


        HashSet<String> set = new HashSet<>();
        System.out.println(set);




    }
}
