package chapter02.lesson03;

public class Question {
    private final String content;
    private final Tutor tutor;

    public Question(String content, Tutor tutor) {
        this.content = content;
        this.tutor = tutor;
    }

    public void print() {
        System.out.println("content=" + content);
        System.out.println("tutor=" + tutor.getName());
    }

}
