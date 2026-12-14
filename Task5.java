public class Task5 {
    static int calls = 0;

    public static void mystery(int n) {
        calls++;

        if (n <= 0) {
            return;
        }

        System.out.print(n + " ");

        mystery(n - 2);

        System.out.print(n + " ");
    }

    public static void main(String[] args) {
        int v = 0;

        System.out.println("mystery(v + 3):");

        mystery(v + 3);

        System.out.println("\nRecursive calls = " + calls);

        System.out.println("\nTask 1 call stack:");
        printTask1Stack(3230, 10);
    }

    public static void printTask1Stack(long n, int base) {
        calls++;

        if (n == 0) {
            System.out.println("Base case: n = 0");
            return;
        }

        System.out.println("Calling with n = " + n);
        printTask1Stack(n / base, base);
        System.out.println("Returning to n = " + n);
    }
}