import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    public static int findMax(int[] arr, int left, int right) {
        calls++;

        if (left == right) {
            return arr[left];
        }

        int mid = (left + right) / 2;

        int maxLeft = findMax(arr, left, mid);
        int maxRight = findMax(arr, mid + 1, right);

        return Math.max(maxLeft, maxRight);
    }

    public static void readArray(Scanner input, int[] arr, int index) {
        if (index == arr.length) {
            return;
        }

        arr[index] = input.nextInt();
        readArray(input, arr, index + 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Array size must be positive.");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        readArray(input, arr, 0);

        calls = 0;
        int result = findMax(arr, 0, n - 1);

        System.out.println("Maximum = " + result);
        System.out.println("Recursive calls = " + calls);
    }
}