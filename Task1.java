import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    public static int digitSum(long n, int base) {
        calls++;

        if (n == 0) {
            return 0;
        }

        return (int)(n % base) + digitSum(n / base, base);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        long x = 3230;

        System.out.println("Enter a non-negative number:");
        long n = input.nextLong();

        System.out.println("Enter base (2 to 36):");
        int base = input.nextInt();

        if (n < 0 || base < 2 || base > 36) {
            System.out.println("Invalid input.");
            return;
        }

        calls = 0;
        System.out.println("Digit sum = " + digitSum(n, base));
        System.out.println("Recursive calls = " + calls);

        calls = 0;
        System.out.println("Your x = " + x);
        System.out.println("Base 10 sum = " + digitSum(x, 10));
        System.out.println("Calls = " + calls);

        calls = 0;
        System.out.println("Base 2 sum = " + digitSum(x, 2));
        System.out.println("Calls = " + calls);
    }
}