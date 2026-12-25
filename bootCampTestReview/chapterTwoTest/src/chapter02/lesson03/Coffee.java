package chapter02.lesson03;

public class Coffee {
    private final String name;
    static int total;

    public Coffee(String name) {
        this.name = name;
    }

    public void sell() {
        total++;
        System.out.println("sold=" + name);
    }

    public static int getTotal() {
        return total;
    }

}
