package chapter02.lesson04;

public class CafeBoard {
    public static void show(Post post) {
        post.print();
        System.out.println("---");
    }

    public static void main(String[] args) {
        show(new Post("menu", "kimbap"));
        show(new NoticePost("closed", "no soup", "hall"));
    }
}
