package part2_exceptions;

public class Exception3 {
    public static void main(String[] args) {
        try {
            Object obj = "строка";
            System.out.println((Integer) obj);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException");
        } catch (ClassCastException e) {
            System.out.println("ClassCastException");
        } catch (Exception e) {
            System.out.println("Общее исключение");
        }
    }
}
