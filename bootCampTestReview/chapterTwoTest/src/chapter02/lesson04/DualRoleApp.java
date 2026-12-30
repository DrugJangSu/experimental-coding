package chapter02.lesson04;

public class DualRoleApp {
    public static void main(String[] args) {
        StampSlip slip = new StampSlip();

        Printable printable = slip;
        Dated dated = slip;

        printable.print();
        System.out.println("day=" + dated.dayLabel());
    }
}
