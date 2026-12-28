package chapter02.lesson04;

public class BasePolymorphismApp {
    public static void main(String[] args) {
        Post post = new Post("exam", "bring id");
        NoticePost notice = new NoticePost("closed", "no class", "cafeteria");
        post.print();
        notice.print();
//        Post p = new NoticePost("closed", "no class", "cafeteria");
//        p.print();
    }
}
