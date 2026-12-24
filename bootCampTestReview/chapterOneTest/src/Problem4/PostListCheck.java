package Problem4;

import java.util.ArrayList;

public class PostListCheck {

    public static void main(String[] args) {
        ArrayList<Post> posts = new ArrayList<>();
        Post post1 = new Post();
        Post post2 = new Post();
        post1.title = "closed";
        post1.body = "no class";
        post2.title = "exam";
        post2.body = "bring id";
        posts.add(post1);
        posts.add(post2);

        for (int i = 0; i < posts.size(); i++) {
            posts.get(i).print();
        }
    }
}
