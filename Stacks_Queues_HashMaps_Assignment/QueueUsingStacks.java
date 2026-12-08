import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class QueueUsingStacks {
    static class MyQueue {
        Deque<Integer> input = new ArrayDeque<>();
        Deque<Integer> output = new ArrayDeque<>();

        void enqueue(int value) {
            input.push(value);
        }

        Integer dequeue() {
            moveIfNeeded();
            return output.isEmpty() ? null : output.pop();
        }

        Integer peek() {
            moveIfNeeded();
            return output.isEmpty() ? null : output.peek();
        }

        boolean isEmpty() {
            return input.isEmpty() && output.isEmpty();
        }

        void moveIfNeeded() {
            if (output.isEmpty()) {
                while (!input.isEmpty()) output.push(input.pop());
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyQueue queue = new MyQueue();
        while (true) {
            System.out.println("1 Enqueue 2 Dequeue 3 Peek 4 Display Empty Status 0 Exit");
            int choice = sc.nextInt();
            if (choice == 0) break;
            if (choice == 1) queue.enqueue(sc.nextInt());
            else if (choice == 2) {
                Integer value = queue.dequeue();
                System.out.println(value == null ? "Queue is empty" : "Removed: " + value);
            } else if (choice == 3) {
                Integer value = queue.peek();
                System.out.println(value == null ? "Queue is empty" : "Front: " + value);
            } else if (choice == 4) System.out.println("Empty: " + queue.isEmpty());
        }
        sc.close();
    }
}
