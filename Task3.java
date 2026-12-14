import java.util.Scanner;

public class Task3 {
    static long linearCalls = 0;
    static long fastCalls = 0;

    public static long powerLinear(long a, int n, long m) {
        linearCalls++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * powerLinear(a, n - 1, m)) % m;
    }

    public static long powerFast(long a, int n, long m) {
        fastCalls++;

        if (n == 0) {
            return 1 % m;
        }

        long half = powerFast(a, n / 2, m);
        long result = (half * half) % m;

        if (n % 2 == 1) {
            result = (result * a) % m;
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a, n, m:");
        long a = input.nextLong();
        int n = input.nextInt();
        long m = input.nextLong();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input.");
            return;
        }

        a = ((a % m) + m) % m;

        linearCalls = 0;
        long linearResult = powerLinear(a, n, m);

        fastCalls = 0;
        long fastResult = powerFast(a, n, m);

        System.out.println("Linear result = " + linearResult);
        System.out.println("Linear calls = " + linearCalls);

        System.out.println("Fast result = " + fastResult);
        System.out.println("Fast calls = " + fastCalls);

        System.out.println("\nCall comparison:");

        int[] values = {10, 100, 1000};
        compareCalls(values, 0);

        System.out.println("\nFor n = 1000000, linear recursion");
        System.out.println("may cause StackOverflowError because");
        System.out.println("it requires too many recursive calls.");
    }

    public static void compareCalls(int[] values, int index) {
        if (index == values.length) {
            return;
        }

        int n = values[index];

        linearCalls = 0;
        powerLinear(3, n, 1000);

        fastCalls = 0;
        powerFast(3, n, 1000);

        System.out.println("n = " + n
                + ": linear = " + linearCalls
                + ", fast = " + fastCalls);

        compareCalls(values, index + 1);
    }
}