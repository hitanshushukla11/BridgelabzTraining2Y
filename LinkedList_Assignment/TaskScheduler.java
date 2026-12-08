import java.util.Scanner;

public class TaskScheduler {
    static class Node {
        int id, priority;
        String name, dueDate;
        Node next;
        Node(int id, String name, int priority, String dueDate) {
            this.id = id;
            this.name = name;
            this.priority = priority;
            this.dueDate = dueDate;
        }
    }

    static Node head, current;
    static int size;

    static void add(int id, String name, int priority, String dueDate, int position) {
        Node n = new Node(id, name, priority, dueDate);
        if (head == null) {
            head = n;
            n.next = n;
        } else if (position <= 1) {
            Node last = head;
            while (last.next != head) last = last.next;
            n.next = head;
            last.next = n;
            head = n;
        } else {
            Node p = head;
            for (int i = 1; i < position - 1 && p.next != head; i++) p = p.next;
            n.next = p.next;
            p.next = n;
        }
        if (current == null) current = head;
        size++;
    }

    static void remove(int id) {
        if (head == null) return;
        Node p = head, prev = null;
        do {
            if (p.id == id) {
                if (size == 1) {
                    head = current = null;
                } else {
                    if (prev == null) {
                        Node last = head;
                        while (last.next != head) last = last.next;
                        head = head.next;
                        last.next = head;
                    } else prev.next = p.next;
                    if (current == p) current = p.next;
                }
                size--;
                return;
            }
            prev = p;
            p = p.next;
        } while (p != head);
    }

    static void nextTask() {
        if (current == null) System.out.println("No tasks available");
        else {
            print(current);
            current = current.next;
        }
    }

    static void searchPriority(int priority) {
        if (head == null) return;
        Node p = head;
        do {
            if (p.priority == priority) print(p);
            p = p.next;
        } while (p != head);
    }

    static void display() {
        if (head == null) {
            System.out.println("No tasks");
            return;
        }
        Node p = head;
        do {
            print(p);
            p = p.next;
        } while (p != head);
    }

    static void print(Node p) {
        System.out.println(p.id + " | " + p.name + " | " + p.priority + " | " + p.dueDate);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add 2 Remove 3 Current and Next 4 Display 5 Search Priority 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("ID Name Priority DueDate Position: ");
                add(sc.nextInt(), sc.next(), sc.nextInt(), sc.next(), sc.nextInt());
            } else if (ch == 2) remove(sc.nextInt());
            else if (ch == 3) nextTask();
            else if (ch == 4) display();
            else if (ch == 5) searchPriority(sc.nextInt());
        }
        sc.close();
    }
}
