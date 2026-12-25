package chapter02.lesson03;

public class ExamSeatNoticeTutorApp {
    public static void main(String[] args) {
        Tutor tutor = new Tutor("lee");

        ExamSeatNoticeTutor notice =
                new ExamSeatNoticeTutor("bring id", "c102", tutor);
        notice.print();
    }
}
