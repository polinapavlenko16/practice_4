package part4_recursion;

import java.util.Scanner;

public class Task6_Prime {

    public static boolean isPrimeRec(int n, int d) {
        if (d * d > n) {
            return true;
        }
        if (n % d == 0) {
            return false;
        }
        return isPrimeRec(n, d + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите n > 1: ");
        int n = sc.nextInt();

        boolean prime = (n == 2) || isPrimeRec(n, 2);
        System.out.println(prime ? "YES" : "NO");
    }
}
