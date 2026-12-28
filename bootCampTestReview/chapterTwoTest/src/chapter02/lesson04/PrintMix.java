package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class PrintMix {
    public static void main(String[] args) {
        List<Printable> lines = new ArrayList<>();
        lines.add(new Post("closed", "no class"));
        lines.add(new LunchSlip());
        lines.add(new CheckSlip());

        for (Printable line : lines) {
            line.print();
            System.out.println("---");
        }
    }
}
