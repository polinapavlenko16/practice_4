package part4_recursion;

import java.util.Scanner;

public class Task8_Palindrome {

    public static boolean isPal(String s, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return isPal(s, left + 1, right - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите слово: ");
        String word = sc.nextLine().trim();

        boolean pal = isPal(word, 0, word.length() - 1);
        System.out.println(pal ? "YES" : "NO");
    }
}
