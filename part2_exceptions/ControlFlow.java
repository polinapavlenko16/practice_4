package part2_exceptions;

public class ControlFlow {
    public static void demo() {
        for (int i = 0; i < 10; i++) {
            if (i == 5) break;
            System.out.print(i + " "); // 0 1 2 3 4
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            if (i % 2 == 0) continue;
            System.out.print(i + " "); // 1 3
        }
        System.out.println();

        System.out.println("Before return");
        return;
        System.out.println("After return");
    }

    public static void main(String[] args) {
        demo();
    }
}
