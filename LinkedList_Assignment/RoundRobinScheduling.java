import java.util.ArrayList;
import java.util.Scanner;

public class RoundRobinScheduling {
    static class Process {
        int id, burst, remaining, waiting, turnaround;
        Process next;
        Process(int id, int burst) {
            this.id = id;
            this.burst = burst;
            this.remaining = burst;
        }
    }

    static Process head, tail;
    static void add(int id, int burst) {
        Process p = new Process(id, burst);
        if (head == null) head = tail = p;
        else {
            tail.next = p;
            p.next = head;
            tail = p;
        }
        if (head == tail) p.next = head;
    }

    static void display() {
        if (head == null) {
            System.out.println("Queue empty");
            return;
        }
        Process p = head;
        do {
            System.out.print("P" + p.id + "(" + p.remaining + ") ");
            p = p.next;
        } while (p != head);
        System.out.println();
    }

    static void run(int quantum) {
        if (head == null || quantum <= 0) return;
        ArrayList<Process> all = new ArrayList<>();
        Process p = head;
        do {
            all.add(p);
            p = p.next;
        } while (p != head);
        int time = 0, completed = 0;
        while (completed < all.size()) {
            p = head;
            Process previous = tail;
            boolean removed = false;
            do {
                if (p.remaining > 0) {
                    int used = Math.min(quantum, p.remaining);
                    time += used;
                    p.remaining -= used;
                    if (p.remaining == 0) {
                        p.turnaround = time;
                        p.waiting = p.turnaround - p.burst;
                        previous.next = p.next;
                        if (p == head) head = p.next;
                        if (p == tail) tail = previous;
                        completed++;
                        removed = true;
                        if (completed == all.size()) head = tail = null;
                        break;
                    }
                }
                previous = p;
                p = p.next;
            } while (p != head);
            System.out.println("Queue after round:");
            display();
            if (!removed && completed < all.size()) {
                boolean any = false;
                for (Process x : all) if (x.remaining > 0) any = true;
                if (!any) break;
            }
        }
        double aw = 0, at = 0;
        for (Process x : all) {
            aw += x.waiting;
            at += x.turnaround;
            System.out.println("P" + x.id + " Waiting=" + x.waiting + " Turnaround=" + x.turnaround);
        }
        System.out.println("Average waiting time: " + aw / all.size());
        System.out.println("Average turnaround time: " + at / all.size());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of processes: ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Process ID and burst time: ");
            add(sc.nextInt(), sc.nextInt());
        }
        System.out.print("Time quantum: ");
        run(sc.nextInt());
        sc.close();
    }
}
