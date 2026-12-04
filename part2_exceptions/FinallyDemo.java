package part2_exceptions;

public class FinallyDemo {
    public static void demo() {
        try {
            System.out.print("A");
            if (true) throw new RuntimeException();
            System.out.print("B");
        } catch (RuntimeException e) {
            System.out.print("C");
        } finally {
            System.out.print("D");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        demo();
    }
}
