package chapter02.lesson03;

public class ExamSeatNoticeTutor extends DeskNote {

    private String room;
    private Tutor tutor;

    public ExamSeatNoticeTutor(String text, String room, Tutor tutor) {
        super(text);
        this.room = room;
        this.tutor = tutor;
    }

    @Override
    public void print() {
        System.out.println("exam");
        super.print();
        System.out.println("room=" + room);
        System.out.println("tutor=" + tutor.getName());
    }

}
