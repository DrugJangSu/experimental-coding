package chapter02.lesson04;

import java.util.ArrayList;
import java.util.List;

public class QuizSeat {
    public static void main(String[] args) {
        List<Post> posts = new ArrayList<>();
        posts.add(new Post("exam", "bring id"));
        posts.add(new NoticePost("closed", "no class", "gate"));
        posts.add(new QuizPost("quiz", "page 3", "b201"));

        for (Post post : posts) {
            post.print();
        }

        for (Post post : posts) {
            if (post instanceof QuizPost) {
                QuizPost quiz = (QuizPost) post;
                System.out.println("quizRoom=" + quiz.getRoom());
            }
        }
    }
}