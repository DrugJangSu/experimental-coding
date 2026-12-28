package chapter02.lesson04;

public class QuizPost extends Post {
    private final String room;

    public QuizPost(String title, String body, String room) {
        super(title, body);
        this.room = room;
    }

    public String getRoom() {
        return room;
    }

    @Override
    public void print() {
        System.out.println("room=" + room);
        super.print();
    }
}