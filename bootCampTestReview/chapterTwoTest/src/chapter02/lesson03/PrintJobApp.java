package chapter02.lesson03;

public class PrintJobApp {
    public static void main(String[] args) {
        PrintJob exam = new PrintJob("exam");
        PrintJob notice = new PrintJob("notice");
        exam.print();
        exam.print();
        notice.print();
        System.out.println("total=" + PrintJob.getTotal());

    }
}
