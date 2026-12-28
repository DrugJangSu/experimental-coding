package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class BoardDigest {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("exam", "bring id"));
        posts.add(new NoticePost("closed", "no class", "gate"));
        posts.add(new NoticePost("closed", "makeup", "cafeteria"));

        for (Post post : posts) {
            post.print();
        }

        int noticeCount = 0;
        for (Post post : posts) {
            if (post instanceof NoticePost) {
                NoticePost notice = (NoticePost) post;
                System.out.println("place=" + notice.getPlace());
                noticeCount = noticeCount +1;
            }
        }
        System.out.println("notices=" + noticeCount);
    }
}
