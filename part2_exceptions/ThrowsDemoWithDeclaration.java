package part2_exceptions;

public class ThrowsDemoWithDeclaration {
    public void getKey() {
        Scanner scanner = new Scanner(System.in);
        String key = scanner.next();
        try {
            printDetails(key);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.isEmpty()) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public static void main(String[] args) {
        new ThrowsDemoWithDeclaration().getKey();
    }
}
