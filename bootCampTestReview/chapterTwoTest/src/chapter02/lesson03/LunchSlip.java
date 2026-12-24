package chapter02.lesson03;

public class LunchSlip {
    private String menu;
    private int price;

    public LunchSlip(String menu, int price) {
        this.menu = menu;
        this.price = price;
    }

    public void print() {
        System.out.println("menu=" + menu + " " + "price=" + price);
    }

}
