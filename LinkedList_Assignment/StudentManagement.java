import java.util.Scanner;

public class StudentManagement {
    static class Node {
        int roll, age;
        String name, grade;
        Node next;
        Node(int roll, String name, int age, String grade) {
            this.roll = roll;
            this.name = name;
            this.age = age;
            this.grade = grade;
        }
    }

    static Node head;

    static void add(int roll, String name, int age, String grade, int position) {
        Node n = new Node(roll, name, age, grade);
        if (position <= 1 || head == null) {
            n.next = head;
            head = n;
            return;
        }
        Node p = head;
        for (int i = 1; i < position - 1 && p.next != null; i++) p = p.next;
        n.next = p.next;
        p.next = n;
    }

    static void delete(int roll) {
        if (head == null) return;
        if (head.roll == roll) {
            head = head.next;
            return;
        }
        Node p = head;
        while (p.next != null && p.next.roll != roll) p = p.next;
        if (p.next != null) p.next = p.next.next;
    }

    static Node search(int roll) {
        for (Node p = head; p != null; p = p.next) if (p.roll == roll) return p;
        return null;
    }

    static void updateGrade(int roll, String grade) {
        Node n = search(roll);
        if (n != null) n.grade = grade;
    }

    static void display() {
        for (Node p = head; p != null; p = p.next)
            System.out.println(p.roll + " | " + p.name + " | " + p.age + " | " + p.grade);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add 2 Delete 3 Search 4 Display 5 Update Grade 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("Roll Name Age Grade Position: ");
                add(sc.nextInt(), sc.next(), sc.nextInt(), sc.next(), sc.nextInt());
            } else if (ch == 2) {
                System.out.print("Roll: ");
                delete(sc.nextInt());
            } else if (ch == 3) {
                Node n = search(sc.nextInt());
                System.out.println(n == null ? "Record not found" : n.roll + " | " + n.name + " | " + n.age + " | " + n.grade);
            } else if (ch == 4) display();
            else if (ch == 5) {
                System.out.print("Roll and new grade: ");
                updateGrade(sc.nextInt(), sc.next());
            }
        }
        sc.close();
    }
}
