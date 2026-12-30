package chapter02.lesson04;

public class ExamNoticeApp {
    public static void main(String[] args) {
        ExamNotice notice = new ExamNotice();
        Printable printable = notice;
        Dated dated = notice;

        printable.print();
        System.out.println("day=" + dated.dayLabel());
    }
}
