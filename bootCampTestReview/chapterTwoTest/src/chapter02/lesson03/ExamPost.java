package chapter02.lesson03;

public class ExamPost extends Post {
    private String room;

    public ExamPost(String title, String body, String room) {
        super(title, body);
        this.room = room;
    }

    @Override
    public void print() {
        super.print();
        System.out.println("room=" + room);
    }
}
