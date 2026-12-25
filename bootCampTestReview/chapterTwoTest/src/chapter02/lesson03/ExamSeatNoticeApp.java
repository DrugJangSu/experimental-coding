package chapter02.lesson03;

public class ExamSeatNoticeApp {
    public static void main(String[] args) {
        ExamSeatNotice notice = new ExamSeatNotice("bring id", "b201");

        notice.print();
//        System.out.println("count=" + notice.getCount());
        System.out.println("count=" + DeskNote.getCount());
    }
}
