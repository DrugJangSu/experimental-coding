package chapter02.lesson03.animal;

public class AnimalApp {
    public static void main(String[] args) {
//        try {
//            Dog dog = new Dog("뽀삐", 3);
//        } catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        } finally {
//            System.out.println("등록 작업 종료");
//            System.out.println("count=" + Animal.getCount());
//        }
        Animal[] zoo = {
                new Dog("뽀삐", 3),
                new Cat("나비", 2),
                new Animal("정체불명", 1)
        };

        for (Animal a : zoo) {
            System.out.println(a.getName() + " -> " + a.move());
        }

    }
}
