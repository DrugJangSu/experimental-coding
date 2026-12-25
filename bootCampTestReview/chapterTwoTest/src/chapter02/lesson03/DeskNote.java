package chapter02.lesson03;

public class DeskNote {
    private final String text;
    private static int count;

    public DeskNote(String text) {
        this.text = text;
        count++;
    }

    public static int getCount() {
        return count;
    }

    public void print() {
        System.out.println("text=" + text);
    }

}
