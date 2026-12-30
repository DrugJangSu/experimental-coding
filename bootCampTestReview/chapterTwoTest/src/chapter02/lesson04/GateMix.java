package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class GateMix {
    public static void main(String[] args) {
        List<Printable> lines = new ArrayList<>();
        lines.add(new Post("exam", "bring id"));
        lines.add(new LunchSlip());
        lines.add(new GateSlip());

        for (Printable line : lines) {
            line.print();
        }
        System.out.println("printed=" + lines.size());
    }
}
