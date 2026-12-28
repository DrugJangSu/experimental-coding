package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class PolyBoard {
    public static void printAll(List<Post> posts) {
        for (Post post : posts) {
            post.print();
            System.out.println("---");
        }
    }

    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("exam", "bring id"));
        posts.add(new NoticePost("closed", "no class", "cafeteria"));

        printAll(posts);
        System.out.println("count=" + Post.getCount());
    }
}
