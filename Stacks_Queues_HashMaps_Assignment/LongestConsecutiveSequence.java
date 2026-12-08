import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class LongestConsecutiveSequence {
    static int longest(int[] values) {
        Set<Integer> numbers = new HashSet<>();
        for (int value : values) numbers.add(value);
        int best = 0;
        for (int value : numbers) {
            if (value == Integer.MIN_VALUE || !numbers.contains(value - 1)) {
                int current = value;
                int length = 1;
                while (current != Integer.MAX_VALUE && numbers.contains(current + 1)) {
                    current++;
                    length++;
                }
                best = Math.max(best, length);
            }
        }
        return best;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] values = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        System.out.println("Longest consecutive sequence length: " + longest(values));
        sc.close();
    }
}
