import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class SlidingWindowMaximum {
    static int[] maximum(int[] values, int k) {
        if (k <= 0 || k > values.length) return new int[0];
        int[] result = new int[values.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < values.length; i++) {
            while (!deque.isEmpty() && deque.peekFirst() <= i - k) deque.removeFirst();
            while (!deque.isEmpty() && values[deque.peekLast()] <= values[i]) deque.removeLast();
            deque.addLast(i);
            if (i >= k - 1) result[i - k + 1] = values[deque.peekFirst()];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] values = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        System.out.print("Window size: ");
        int k = sc.nextInt();
        int[] result = maximum(values, k);
        if (result.length == 0) System.out.println("Invalid window size");
        else {
            for (int value : result) System.out.print(value + " ");
            System.out.println();
        }
        sc.close();
    }
}
