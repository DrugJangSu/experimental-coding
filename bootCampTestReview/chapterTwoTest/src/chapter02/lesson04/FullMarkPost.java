package chapter02.lesson04;

public class FullMarkPost extends Post{
    public FullMarkPost(String title, String body) {
        super(title, body);
    }

    @Override
    public void print() {
        System.out.println("perfect=100");
        super.print();
    }

    public static void main(String[] args) {
        Post card = new FullMarkPost("quiz", "well done");
        card.print();

    }
}
