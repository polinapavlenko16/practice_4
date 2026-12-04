package part2_exceptions;

public class ThrowsDemoWithPropagation {
    private String getDetails(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
        System.out.println(message);
    }

    public void getKey() {
        Scanner scanner = new Scanner(System.in);
        String key = scanner.next();
        try {
            printDetails(key);
        } catch (Exception e) {
            throw e;
        }
    }

    public static void main(String[] args) {
        ThrowsDemoWithPropagation demo = new ThrowsDemoWithPropagation();
        demo.getKey();
    }
}
