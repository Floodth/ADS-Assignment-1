import java.util.Scanner;

public class Task4 {
    static long calls = 0;

    public static long G(int n, long p, long q) {
        calls++;

        if (n == 0) {
            return p;
        }

        if (n == 1) {
            return q;
        }

        return G(n - 1, p, q) + G(n - 2, p, q);
    }

    public static void printCallCounts(int n) {
        calls = 0;
        G(n, 0, 1);
        System.out.println("n = " + n + ", calls = " + calls);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter p, q and n:");
        long p = input.nextLong();
        long q = input.nextLong();
        int n = input.nextInt();

        if (n < 0 || n > 40) {
            System.out.println("Please enter n between 0 and 40.");
            return;
        }

        calls = 0;
        long result = G(n, p, q);

        System.out.println("G(" + n + ") = " + result);
        System.out.println("Recursive calls = " + calls);

        System.out.println("\nRequired results:");

        calls = 0;
        System.out.println("G(20), p=0, q=1: " + G(20, 0, 1));

        calls = 0;
        System.out.println("G(20), p=2, q=5: " + G(20, 2, 5));

        System.out.println("\nCall counts:");
        printCallCounts(5);
        printCallCounts(10);
        printCallCounts(15);
        printCallCounts(20);
    }
}