import java.util.Scanner;
import java.util.Stack;

public class StockSpan {
    static int[] calculateSpan(int[] prices) {
        int[] span = new int[prices.length];
        Stack<Integer> indices = new Stack<>();
        for (int i = 0; i < prices.length; i++) {
            while (!indices.isEmpty() && prices[indices.peek()] <= prices[i]) indices.pop();
            span[i] = indices.isEmpty() ? i + 1 : i - indices.peek();
            indices.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of days: ");
        int n = sc.nextInt();
        int[] prices = new int[n];
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) prices[i] = sc.nextInt();
        int[] result = calculateSpan(prices);
        for (int value : result) System.out.print(value + " ");
        System.out.println();
        sc.close();
    }
}
