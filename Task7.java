import java.util.Scanner;

public class Task7 {
    static long calls = 0;

    public static void generateStrings(
            int n, String current, char previous, int position) {

        calls++;

        if (position == n) {
            System.out.print(current + " ");
            return;
        }

        if (previous != 'a') {
            generateStrings(n, current + "a", 'a', position + 1);
        }

        if (previous != 'b') {
            generateStrings(n, current + "b", 'b', position + 1);
        }

        if (previous != 'c') {
            generateStrings(n, current + "c", 'c', position + 1);
        }
    }

    public static long countValidStrings(int n) {
        if (n == 0) {
            return 1;
        }

        return 3 * powerOfTwo(n - 1);
    }

    public static long powerOfTwo(int n) {
        if (n == 0) {
            return 1;
        }

        return 2 * powerOfTwo(n - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter string length n:");
        int n = input.nextInt();

        if (n < 0 || n > 10) {
            System.out.println("Enter n between 0 and 10.");
            return;
        }

        calls = 0;

        System.out.println("Valid strings:");

        if (n == 0) {
            System.out.println("(empty string)");
        } else {
            generateStrings(n, "", ' ', 0);
        }

        System.out.println("\nRecursive calls = " + calls);
        System.out.println("Expected number of strings = "
                + countValidStrings(n));
    }
}