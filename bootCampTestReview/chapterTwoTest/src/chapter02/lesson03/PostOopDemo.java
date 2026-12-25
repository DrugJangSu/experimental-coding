package chapter02.lesson03;

public class PostOopDemo {
    public static void main(String[] args) {
//        Post post = new Post();
//        post.title = "closed";
//        post.body = "no class";
//        post.print();

//        Post post = new Post("closed", "no class");
//        post.print();
//        System.out.println("read=" + post.getTitle());

        Post first = new Post("closed", "no class");
        Post second = new Post("exam", "bring id");
        first.print();
        second.print();
        System.out.println("count=" + Post.getCount());
        NoticePost notice = new NoticePost("closed", "no class", "cafeteria");
        notice.print();
        System.out.println("count=" + Post.getCount());

    }
}
