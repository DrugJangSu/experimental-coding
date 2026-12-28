package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class PolyCast {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("exam", "bring id"));
        posts.add(new NoticePost("closed", "no class", "cafeteria"));

        for (Post post : posts) {
            post.print();
            if (post instanceof NoticePost) {
                NoticePost notice = (NoticePost) post;
                System.out.println("hall=" + notice.getPlace());
            }
            System.out.println("---");
        }
    }
}
