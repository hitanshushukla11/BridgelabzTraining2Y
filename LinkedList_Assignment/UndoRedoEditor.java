import java.util.Scanner;

public class UndoRedoEditor {
    static class Node {
        String text;
        Node prev, next;
        Node(String text) { this.text = text; }
    }

    static Node head, tail, current;
    static int size;
    static final int LIMIT = 10;

    static void addState(String text) {
        if (current != null) {
            current.next = null;
            tail = current;
        }
        Node n = new Node(text);
        if (head == null) head = tail = current = n;
        else {
            tail.next = n;
            n.prev = tail;
            tail = current = n;
        }
        size++;
        while (size > LIMIT) {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    static void undo() {
        if (current != null && current.prev != null) current = current.prev;
        else System.out.println("Nothing to undo");
    }

    static void redo() {
        if (current != null && current.next != null) current = current.next;
        else System.out.println("Nothing to redo");
    }

    static void show() {
        System.out.println(current == null ? "" : current.text);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        addState("");
        while (true) {
            System.out.println("1 Type/Replace Text 2 Undo 3 Redo 4 Show Current 0 Exit");
            int ch = sc.nextInt();
            sc.nextLine();
            if (ch == 0) break;
            if (ch == 1) addState(sc.nextLine());
            else if (ch == 2) undo();
            else if (ch == 3) redo();
            else if (ch == 4) show();
        }
        sc.close();
    }
}
