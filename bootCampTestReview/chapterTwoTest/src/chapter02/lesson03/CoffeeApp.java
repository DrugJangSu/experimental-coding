package chapter02.lesson03;

public class CoffeeApp {
    public static void main(String[] args) {
        Coffee americano = new Coffee("Americano");
        Coffee latte = new Coffee("Latte");

        americano.sell();
        americano.sell();
        latte.sell();

        System.out.println("total=" + Coffee.getTotal());
    }
}
