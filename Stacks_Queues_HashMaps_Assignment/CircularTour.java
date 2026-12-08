import java.util.Scanner;

public class CircularTour {
    static int findStart(int[] petrol, int[] distance) {
        int total = 0, current = 0, start = 0;
        for (int i = 0; i < petrol.length; i++) {
            int balance = petrol[i] - distance[i];
            total += balance;
            current += balance;
            if (current < 0) {
                start = i + 1;
                current = 0;
            }
        }
        return total >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of petrol pumps: ");
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] distance = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Petrol and distance for pump " + (i + 1) + ": ");
            petrol[i] = sc.nextInt();
            distance[i] = sc.nextInt();
        }
        int start = findStart(petrol, distance);
        System.out.println(start == -1 ? "No possible circular tour" : "Start at pump index " + start);
        sc.close();
    }
}
