import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ZeroSumSubarrays {
    static void printSubarrays(int[] values) {
        Map<Long, Integer> firstIndex = new HashMap<>();
        long prefix = 0;
        firstIndex.put(0L, -1);
        boolean found = false;
        for (int i = 0; i < values.length; i++) {
            prefix += values[i];
            if (firstIndex.containsKey(prefix)) {
                int start = firstIndex.get(prefix) + 1;
                System.out.println("Subarray from index " + start + " to " + i);
                found = true;
            } else firstIndex.put(prefix, i);
        }
        if (!found) System.out.println("No zero-sum subarray found");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] values = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        printSubarrays(values);
        sc.close();
    }
}
