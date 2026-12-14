import java.util.Scanner;

public class Task6 {
    static long calls = 0;
    static long moves = 0;

    public static void hanoi(int n, char from, char to, char auxiliary) {
        calls++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, auxiliary, to);

        System.out.println("Disk " + n + ": " + from + " -> " + to);
        moves++;

        hanoi(n - 1, auxiliary, to, from);
    }

    public static long countMoves(int n) {
        if (n == 0) {
            return 0;
        }

        return 2 * countMoves(n - 1) + 1;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of disks:");
        int n = input.nextInt();

        if (n < 0 || n > 20) {
            System.out.println("Enter n between 0 and 20.");
            return;
        }

        calls = 0;
        moves = 0;

        hanoi(n, 'A', 'C', 'B');

        System.out.println("Total moves = " + moves);
        System.out.println("Recursive calls = " + calls);

        System.out.println("\nMove counts:");

        printMoveCounts(1, 6);

        System.out.println("\nFormula: 2^n - 1");

        System.out.println("For n=10, disk 3 moves "
                + diskMoves(10, 3) + " times.");
    }

    public static void printMoveCounts(int n, int max) {
        if (n > max) {
            return;
        }

        System.out.println("n = " + n + ": " + countMoves(n));
        printMoveCounts(n + 1, max);
    }

    public static long diskMoves(int n, int disk) {
        if (disk < 1 || disk > n) {
            return 0;
        }

        return powerOfTwo(n - disk);
    }

    public static long powerOfTwo(int n) {
        if (n == 0) {
            return 1;
        }

        return 2 * powerOfTwo(n - 1);
    }
}