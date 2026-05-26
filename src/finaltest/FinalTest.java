package finaltest;

public class FinalTest {
    public static void main(String[] args) {
        final int NUMBER = 100;
        System.out.println(NUMBER);
        System.out.println(NUMBER+100);;
        final Student STU = new Student ();
        System.out.println(STU.name);
        System.out.println(STU.age);
    }
}
