package chapter02.lesson03;

public class ExamSeatNotice extends DeskNote {
    private String room;

    public ExamSeatNotice(String text, String room) {
        super(text);
        this.room = room;
    }

    @Override
    public void print() {
        System.out.println("exam");
        super.print();
        System.out.println("room=" + room);
    }

}
