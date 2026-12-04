package part2_exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exception2WithTryCatch {
    public void exceptionDemo() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            int i = Integer.parseInt(scanner.next());
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введено не целое число.");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: деление на ноль.");
        }
    }
}
