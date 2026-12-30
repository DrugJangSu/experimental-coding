package etc;

public class StringHash {
    public int hash(int x, int m, String myStr) {
        long hash = 0;

        for (int i = 0; i < myStr.length(); i++) {
            int value = myStr.charAt(i) - 'a' + 1;
            hash = (hash * x + value) % m;
        }

        return (int) hash;
    }
}

class Main {
    public static void main(String[] args) {
        StringHash stringHash = new StringHash();
        int result = stringHash.hash(30, 1000, "abcd");
        System.out.println("result = " + result);
    }
}