import java.util.Scanner;

public class Main {
    static final int X = 3230;
    static final int V = 0;

    static long task1Calls = 0;
    static long task2Calls = 0;
    static long linearPowerCalls = 0;
    static long fastPowerCalls = 0;
    static long task4Calls = 0;
    static long hanoiCalls = 0;
    static long task7Calls = 0;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("ASSIGNMENT 1: RECURSION");
        System.out.println("Barcode: 263230, x = " + X + ", v = " + V);

        // TASK 1
        task1Calls = 0;
        int sum10 = digitSum(X, 10);
        long calls10 = task1Calls;

        task1Calls = 0;
        int sum2 = digitSum(X, 2);
        long calls2 = task1Calls;

        System.out.println("\nTASK 1: DIGIT SUM");
        System.out.println("Digit sum of " + X + " in base 10 = " + sum10);
        System.out.println("Digit sum of " + X + " in base 2 = " + sum2);
        System.out.println("Calls (base 10): " + calls10);
        System.out.println("Calls (base 2): " + calls2);

        // TASK 2
        System.out.println("\nTASK 2: MAXIMUM OF AN ARRAY");
        System.out.print("Enter array size (positive integer): ");
        int size = input.nextInt();

        if (size <= 0) {
            System.out.println("Array size must be positive. Task 2 skipped.");
        } else {
            int[] values = new int[size];
            System.out.println("Enter " + size + " integers:");
            readArray(input, values, 0);

            task2Calls = 0;
            int maximum = findMaximum(values, 0, values.length - 1);
            System.out.println("Maximum = " + maximum);
            System.out.println("Calls = " + task2Calls);
        }

        // TASK 3
        System.out.println("\nTASK 3: MODULAR EXPONENTIATION");
        int modulus = 1000;
        linearPowerCalls = 0;
        long resultLinear = powerLinear(3, X, modulus);
        long callsLinearX = linearPowerCalls;

        fastPowerCalls = 0;
        long resultFast = powerFast(3, X, modulus);
        long callsFastX = fastPowerCalls;

        System.out.println("3^" + X + " mod 1000 = " + resultFast);
        System.out.println("Linear method calls for x = " + callsLinearX);
        System.out.println("Fast method calls for x = " + callsFastX);
        System.out.println("Both methods agree: " + (resultLinear == resultFast));

        int[] exponents = {10, 100, 1000};
        System.out.println("\nCall-count comparison:");
        forTask3(exponents, 0);

        // TASK 4
        System.out.println("\nTASK 4: RECURSIVE SEQUENCE");
        task4Calls = 0;
        int g20a = sequence(0, 1, 20);
        long callsG20a = task4Calls;

        task4Calls = 0;
        int g20b = sequence(2, 5, 20);
        long callsG20b = task4Calls;

        System.out.println("G(20), p=0, q=1: " + g20a);
        System.out.println("Calls: " + callsG20a);
        System.out.println("G(20), p=2, q=5: " + g20b);
        System.out.println("Calls: " + callsG20b);
        System.out.println("\nCall counts for n = 5, 10, 15, 20:");
        printSequenceCallCounts(new int[]{5, 10, 15, 20}, 0);

        // TASK 5
        System.out.println("\nTASK 5: MYSTERY");
        System.out.println("mystery(v + 3) = mystery(" + (V + 3) + ")");
        System.out.print("Output: ");
        mystery(V + 3);
        System.out.println();

        // TASK 6
        System.out.println("\nTASK 6: TOWER OF HANOI");
        hanoiCalls = 0;
        int moves = hanoi(4, 'A', 'C', 'B');
        System.out.println("Total moves for n=4: " + moves);
        System.out.println("Recursive calls for n=4: " + hanoiCalls);
        System.out.println("Move counts n=1..6:");
        printHanoiCounts(1, 6);
        System.out.println("For n=10, disk 3 moves: " + powerOfTwo(7));

        // TASK 7
        System.out.println("\nTASK 7: VARIANT 0");
        System.out.print("Enter string length n (non-negative integer): ");
        int n = input.nextInt();

        if (n < 0) {
            System.out.println("n cannot be negative. Task 7 skipped.");
        } else {
            task7Calls = 0;
            System.out.println("Strings:");
            generateStrings(n, "", ' ', 0);
            System.out.println("\nNumber of recursive calls = " + task7Calls);
            System.out.println("Expected number of strings = " + countValidStrings(n));
        }

        input.close();
    }

    // TASK 1: Sum of digits in a given base.
    // Assumes n >= 0 and base >= 2.
    public static int digitSum(int n, int base) {
        task1Calls++;
        if (n == 0) {
            return 0;
        }
        return (n % base) + digitSum(n / base, base);
    }

    // Recursive input helper for the array.
    public static void readArray(Scanner input, int[] array, int index) {
        if (index == array.length) {
            return;
        }
        array[index] = input.nextInt();
        readArray(input, array, index + 1);
    }

    // TASK 2: Maximum value in an array segment.
    public static int findMaximum(int[] array, int left, int right) {
        task2Calls++;
        if (left == right) {
            return array[left];
        }

        int middle = left + (right - left) / 2;
        int maxLeft = findMaximum(array, left, middle);
        int maxRight = findMaximum(array, middle + 1, right);

        return Math.max(maxLeft, maxRight);
    }

    // TASK 3: Linear recursive modular exponentiation.
    public static long powerLinear(long a, int n, long mod) {
        linearPowerCalls++;
        if (n == 0) {
            return 1 % mod;
        }
        return (a * powerLinear(a, n - 1, mod)) % mod;
    }

    // TASK 3: Fast recursive modular exponentiation.
    public static long powerFast(long a, int n, long mod) {
        fastPowerCalls++;
        if (n == 0) {
            return 1 % mod;
        }

        long half = powerFast(a, n / 2, mod);
        long result = (half * half) % mod;

        if (n % 2 == 1) {
            result = (result * a) % mod;
        }
        return result;
    }

    // TASK 3: Print call counts for the required exponents.
    public static void forTask3(int[] exponents, int index) {
        if (index == exponents.length) {
            return;
        }

        int exponent = exponents[index];

        linearPowerCalls = 0;
        powerLinear(3, exponent, 1000);
        long linearCount = linearPowerCalls;

        fastPowerCalls = 0;
        powerFast(3, exponent, 1000);
        long fastCount = fastPowerCalls;

        System.out.println("n=" + exponent
                + ": linear=" + linearCount
                + ", fast=" + fastCount);

        forTask3(exponents, index + 1);
    }

    // TASK 4: G(0)=p, G(1)=q, G(n)=G(n-1)+G(n-2).
    public static int sequence(int p, int q, int n) {
        task4Calls++;
        if (n == 0) {
            return p;
        }
        if (n == 1) {
            return q;
        }
        return sequence(p, q, n - 1) + sequence(p, q, n - 2);
    }

    public static void printSequenceCallCounts(int[] ns, int index) {
        if (index == ns.length) {
            return;
        }

        task4Calls = 0;
        sequence(0, 1, ns[index]);
        System.out.println("n=" + ns[index] + ": " + task4Calls + " calls");

        printSequenceCallCounts(ns, index + 1);
    }

    // TASK 5: Given mystery function.
    public static void mystery(int n) {
        if (n <= 0) {
            return;
        }
        System.out.print(n + " ");
        mystery(n - 2);
        System.out.print(n + " ");
    }

    // TASK 6: Tower of Hanoi. Returns the number of moves.
    public static int hanoi(int n, char from, char to, char auxiliary) {
        hanoiCalls++;
        if (n == 0) {
            return 0;
        }

        int first = hanoi(n - 1, from, auxiliary, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        int second = hanoi(n - 1, auxiliary, to, from);

        return first + 1 + second;
    }

    public static void printHanoiCounts(int n, int maximum) {
        if (n > maximum) {
            return;
        }
        System.out.println("n=" + n + ": " + (powerOfTwo(n) - 1) + " moves");
        printHanoiCounts(n + 1, maximum);
    }

    public static int powerOfTwo(int exponent) {
        if (exponent == 0) {
            return 1;
        }
        return 2 * powerOfTwo(exponent - 1);
    }

    // TASK 7, variant 0:
    // Generate strings over {a,b,c} with no equal adjacent characters.
    public static void generateStrings(int n, String current, char previous, int position) {
        task7Calls++;

        if (position == n) {
            System.out.print(current + " ");
            return;
        }

        generateNextIfAllowed(n, current, previous, position, 'a');
        generateNextIfAllowed(n, current, previous, position, 'b');
        generateNextIfAllowed(n, current, previous, position, 'c');
    }

    public static void generateNextIfAllowed(
            int n, String current, char previous, int position, char next) {
        if (next != previous) {
            generateStrings(n, current + next, next, position + 1);
        }
    }

    // Number of valid strings: 1 when n=0, otherwise 3*2^(n-1).
    public static long countValidStrings(int n) {
        if (n == 0) {
            return 1;
        }
        return 3 * powerOfTwoLong(n - 1);
    }

    public static long powerOfTwoLong(int exponent) {
        if (exponent == 0) {
            return 1;
        }
        return 2 * powerOfTwoLong(exponent - 1);
    }
}
