package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class HallFirst {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("exam", "bring id"));
        posts.add(new NoticePost("closed", "no class", "gate"));
        posts.add(new NoticePost("closed", "makeup", "cafeteria"));

        String firstPlace = "missing";
        for (Post post : posts) {
            if (post instanceof NoticePost) {
                NoticePost notice = (NoticePost) post;
                firstPlace = notice.getPlace();
                break;
            }
        }
        System.out.println("first=" + firstPlace);
    }
}