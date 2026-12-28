package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class HallAsk {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("kimbap", "4500"));
        posts.add(new NoticePost("closed", "no soup", "hall"));

        for (Post post : posts) {
            if (post instanceof NoticePost) {
                NoticePost notice = (NoticePost) post;
                System.out.println("hall=" + notice.getPlace());
            }
        }
    }
}
