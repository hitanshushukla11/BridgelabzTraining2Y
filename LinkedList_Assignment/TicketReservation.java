import java.util.Scanner;

public class TicketReservation {
    static class Node {
        int id, seat;
        String customer, movie, bookingTime;
        Node next;
        Node(int id, String customer, String movie, int seat, String bookingTime) {
            this.id = id;
            this.customer = customer;
            this.movie = movie;
            this.seat = seat;
            this.bookingTime = bookingTime;
        }
    }

    static Node head, tail;
    static int count;

    static void add(int id, String customer, String movie, int seat, String time) {
        Node n = new Node(id, customer, movie, seat, time);
        if (head == null) head = tail = n;
        else {
            tail.next = n;
            tail = n;
        }
        tail.next = head;
        count++;
    }

    static void remove(int id) {
        if (head == null) return;
        Node p = head, prev = tail;
        do {
            if (p.id == id) {
                if (count == 1) head = tail = null;
                else {
                    prev.next = p.next;
                    if (p == head) head = p.next;
                    if (p == tail) tail = prev;
                    tail.next = head;
                }
                count--;
                return;
            }
            prev = p;
            p = p.next;
        } while (p != head);
    }

    static void search(String key) {
        if (head == null) return;
        Node p = head;
        do {
            if (p.customer.equalsIgnoreCase(key) || p.movie.equalsIgnoreCase(key)) print(p);
            p = p.next;
        } while (p != head);
    }

    static void display() {
        if (head == null) {
            System.out.println("No reservations");
            return;
        }
        Node p = head;
        do {
            print(p);
            p = p.next;
        } while (p != head);
    }

    static void print(Node p) {
        System.out.println(p.id + " | " + p.customer + " | " + p.movie + " | " + p.seat + " | " + p.bookingTime);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Book Ticket 2 Cancel Ticket 3 Display 4 Search 5 Count 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) {
                System.out.print("TicketID Customer Movie Seat BookingTime: ");
                add(sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.next());
            } else if (ch == 2) remove(sc.nextInt());
            else if (ch == 3) display();
            else if (ch == 4) search(sc.next());
            else if (ch == 5) System.out.println("Booked tickets: " + count);
        }
        sc.close();
    }
}
