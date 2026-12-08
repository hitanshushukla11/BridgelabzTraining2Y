import java.util.Scanner;

public class InventoryManagement {
    static class Node {
        String name;
        int id, quantity;
        double price;
        Node next;
        Node(String name, int id, int quantity, double price) {
            this.name = name;
            this.id = id;
            this.quantity = quantity;
            this.price = price;
        }
    }

    static Node head;

    static void add(String name, int id, int quantity, double price, int position) {
        Node n = new Node(name, id, quantity, price);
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

    static void remove(int id) {
        if (head == null) return;
        if (head.id == id) {
            head = head.next;
            return;
        }
        Node p = head;
        while (p.next != null && p.next.id != id) p = p.next;
        if (p.next != null) p.next = p.next.next;
    }

    static void updateQuantity(int id, int quantity) {
        for (Node p = head; p != null; p = p.next) if (p.id == id) p.quantity = quantity;
    }

    static void search(String key) {
        boolean found = false;
        for (Node p = head; p != null; p = p.next) {
            if (String.valueOf(p.id).equals(key) || p.name.equalsIgnoreCase(key)) {
                print(p);
                found = true;
            }
        }
        if (!found) System.out.println("Item not found");
    }

    static double totalValue() {
        double total = 0;
        for (Node p = head; p != null; p = p.next) total += p.price * p.quantity;
        return total;
    }

    static void sort(boolean byName, boolean ascending) {
        for (Node a = head; a != null; a = a.next) {
            for (Node b = a.next; b != null; b = b.next) {
                int cmp = byName ? a.name.compareToIgnoreCase(b.name) : Double.compare(a.price, b.price);
                if ((!ascending && cmp < 0) || (ascending && cmp > 0)) {
                    String name = a.name; a.name = b.name; b.name = name;
                    int id = a.id; a.id = b.id; b.id = id;
                    int q = a.quantity; a.quantity = b.quantity; b.quantity = q;
                    double price = a.price; a.price = b.price; b.price = price;
                }
            }
        }
    }

    static void display() {
        for (Node p = head; p != null; p = p.next) print(p);
    }

    static void print(Node p) {
        System.out.println(p.name + " | " + p.id + " | " + p.quantity + " | " + p.price);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add 2 Remove 3 Update Quantity 4 Search 5 Total Value 6 Sort 7 Display 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("Name ID Quantity Price Position: ");
                add(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextDouble(), sc.nextInt());
            } else if (ch == 2) remove(sc.nextInt());
            else if (ch == 3) updateQuantity(sc.nextInt(), sc.nextInt());
            else if (ch == 4) search(sc.next());
            else if (ch == 5) System.out.println("Total inventory value: " + totalValue());
            else if (ch == 6) {
                System.out.println("1 Name 2 Price; 1 Ascending 2 Descending");
                int field = sc.nextInt(), order = sc.nextInt();
                sort(field == 1, order == 1);
            } else if (ch == 7) display();
        }
        sc.close();
    }
}
