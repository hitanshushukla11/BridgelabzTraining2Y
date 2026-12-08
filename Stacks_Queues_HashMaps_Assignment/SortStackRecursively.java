import java.util.Scanner;
import java.util.Stack;

public class SortStackRecursively {
    static void sort(Stack<Integer> stack) {
        if (stack.isEmpty()) return;
        int value = stack.pop();
        sort(stack);
        insertSorted(stack, value);
    }

    static void insertSorted(Stack<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();
        System.out.print("Number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) stack.push(sc.nextInt());
        sort(stack);
        System.out.println("Stack from bottom to top: " + stack);
        sc.close();
    }
}
