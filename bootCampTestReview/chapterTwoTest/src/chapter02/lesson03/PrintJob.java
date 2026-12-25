package chapter02.lesson03;

public class PrintJob {
    private String document;
    private static int total = 0;

    public PrintJob(String document) {
        this.document = document;
    }

    public void print() {
        total++;
        System.out.println("doc=" + document);
    }

    public static int getTotal() {
        return total;
    }

}
