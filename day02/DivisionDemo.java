package day02;

public class DivisionDemo {
    public static void main(String[] args) {
        int totalItems = 24;
        for (int groupCount : new int[] {0, 6}) {
            try {
                int itemsPerGroup = totalItems / groupCount;
                System.out.println("Items per group: " + itemsPerGroup);
            } catch (ArithmeticException error) {
                System.out.println("Cannot divide items into zero groups.");
            }
        }
    }
}
