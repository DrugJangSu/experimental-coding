package chapter02.lesson03.animal;

public class Cat extends Animal {
    public Cat(String name, int age) {
        super(name, age);
    }

    @Override
    public String sound() {
        return "야옹";
    }

    @Override
    public String move() {
        return "살금살금 걷는다";
    }
}
