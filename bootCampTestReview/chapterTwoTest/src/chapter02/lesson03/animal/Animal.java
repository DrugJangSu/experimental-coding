package chapter02.lesson03.animal;

public class Animal {
    private String name;
    private int age;
    private static int count = 0;

    public Animal(String name, int age) {
        if (age <= 0) {
            throw new IllegalArgumentException("나이는 1 이상이어야 합니다.");
        }
        this.name = name;
        this.age = age;
        count++;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String sound() {
        return "...";
    }

    public String move() {
        return "이동한다";
    }

    public static int getCount() {
        return count;
    }
}
