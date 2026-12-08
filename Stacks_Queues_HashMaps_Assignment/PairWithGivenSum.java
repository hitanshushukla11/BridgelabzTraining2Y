import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class PairWithGivenSum {
    static boolean hasPair(int[] values, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int value : values) {
            if (seen.contains(target - value)) {
                System.out.println("Pair: " + (target - value) + " and " + value);
                return true;
            }
            seen.add(value);
        }
        return false;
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
        if (!hasPair(values, target)) System.out.println("No pair found");
        sc.close();
    }
}
