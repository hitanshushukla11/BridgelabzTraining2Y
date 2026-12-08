import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TwoSum {
    static int[] findIndices(int[] values, int target) {
        Map<Integer, Integer> indices = new HashMap<>();
        for (int i = 0; i < values.length; i++) {
            int needed = target - values[i];
            if (indices.containsKey(needed)) return new int[]{indices.get(needed), i};
            indices.put(values[i], i);
        }
        return new int[0];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] values = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) values[i] = sc.nextInt();
        System.out.print("Target sum: ");
        int target = sc.nextInt();
        int[] result = findIndices(values, target);
        if (result.length == 0) System.out.println("No solution found");
        else System.out.println("Indices: " + result[0] + " and " + result[1]);
        sc.close();
    }
}
