package chapter02.lesson04;

public class LinePrinter {
    private final Printable target;

    public LinePrinter(Printable target) {
        this.target = target;
    }

    public void run() {
        target.print();
    }

}

