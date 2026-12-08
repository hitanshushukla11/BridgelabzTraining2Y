import java.util.Scanner;

public class LibraryManagement {
    static class Node {
        String title, author, genre, status;
        int id;
        Node prev, next;
        Node(String title, String author, String genre, int id, String status) {
            this.title = title;
            this.author = author;
            this.genre = genre;
            this.id = id;
            this.status = status;
        }
    }

    static Node head, tail;
    static int count;

    static void add(String title, String author, String genre, int id, String status, int position) {
        Node n = new Node(title, author, genre, id, status);
        if (head == null) head = tail = n;
        else if (position <= 1) {
            n.next = head;
            head.prev = n;
            head = n;
        } else {
            Node p = head;
            for (int i = 1; i < position - 1 && p.next != null; i++) p = p.next;
            n.next = p.next;
            n.prev = p;
            if (p.next != null) p.next.prev = n;
            else tail = n;
            p.next = n;
        }
        count++;
    }

    static void remove(int id) {
        for (Node p = head; p != null; p = p.next) {
            if (p.id == id) {
                if (p.prev != null) p.prev.next = p.next;
                else head = p.next;
                if (p.next != null) p.next.prev = p.prev;
                else tail = p.prev;
                count--;
                return;
            }
        }
    }

    static void search(String key) {
        boolean found = false;
        for (Node p = head; p != null; p = p.next) {
            if (p.title.equalsIgnoreCase(key) || p.author.equalsIgnoreCase(key)) {
                print(p);
                found = true;
            }
        }
        if (!found) System.out.println("Book not found");
    }

    static void updateStatus(int id, String status) {
        for (Node p = head; p != null; p = p.next) if (p.id == id) p.status = status;
    }

    static void display(boolean reverse) {
        for (Node p = reverse ? tail : head; p != null; p = reverse ? p.prev : p.next) print(p);
    }

    static void print(Node p) {
        System.out.println(p.title + " | " + p.author + " | " + p.genre + " | " + p.id + " | " + p.status);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add 2 Remove 3 Search 4 Update Status 5 Forward 6 Reverse 7 Count 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("Title Author Genre ID Status Position: ");
                add(sc.next(), sc.next(), sc.next(), sc.nextInt(), sc.next(), sc.nextInt());
            } else if (ch == 2) remove(sc.nextInt());
            else if (ch == 3) search(sc.next());
            else if (ch == 4) updateStatus(sc.nextInt(), sc.next());
            else if (ch == 5) display(false);
            else if (ch == 6) display(true);
            else if (ch == 7) System.out.println("Total books: " + count);
        }
        sc.close();
    }
}
