import java.util.Scanner;

public class MovieManagement {
    static class Node {
        String title, director;
        int year;
        double rating;
        Node prev, next;
        Node(String title, String director, int year, double rating) {
            this.title = title;
            this.director = director;
            this.year = year;
            this.rating = rating;
        }
    }

    static Node head, tail;

    static void add(String title, String director, int year, double rating, int position) {
        Node n = new Node(title, director, year, rating);
        if (head == null) {
            head = tail = n;
            return;
        }
        if (position <= 1) {
            n.next = head;
            head.prev = n;
            head = n;
            return;
        }
        Node p = head;
        for (int i = 1; i < position - 1 && p.next != null; i++) p = p.next;
        n.next = p.next;
        n.prev = p;
        if (p.next != null) p.next.prev = n;
        else tail = n;
        p.next = n;
    }

    static void remove(String title) {
        Node p = head;
        while (p != null && !p.title.equalsIgnoreCase(title)) p = p.next;
        if (p == null) return;
        if (p.prev != null) p.prev.next = p.next;
        else head = p.next;
        if (p.next != null) p.next.prev = p.prev;
        else tail = p.prev;
    }

    static void search(String key, boolean byDirector) {
        boolean found = false;
        for (Node p = head; p != null; p = p.next) {
            if (byDirector ? p.director.equalsIgnoreCase(key) : String.valueOf(p.rating).equals(key)) {
                print(p);
                found = true;
            }
        }
        if (!found) System.out.println("No matching movie found");
    }

    static void update(String title, double rating) {
        for (Node p = head; p != null; p = p.next)
            if (p.title.equalsIgnoreCase(title)) p.rating = rating;
    }

    static void print(Node p) {
        System.out.println(p.title + " | " + p.director + " | " + p.year + " | " + p.rating);
    }

    static void display(boolean reverse) {
        for (Node p = reverse ? tail : head; p != null; p = reverse ? p.prev : p.next) print(p);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add 2 Remove 3 Search Director 4 Search Rating 5 Forward 6 Reverse 7 Update Rating 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("Title Director Year Rating Position: ");
                add(sc.next(), sc.next(), sc.nextInt(), sc.nextDouble(), sc.nextInt());
            } else if (ch == 2) remove(sc.next());
            else if (ch == 3) search(sc.next(), true);
            else if (ch == 4) search(sc.next(), false);
            else if (ch == 5) display(false);
            else if (ch == 6) display(true);
            else if (ch == 7) update(sc.next(), sc.nextDouble());
        }
        sc.close();
    }
}
