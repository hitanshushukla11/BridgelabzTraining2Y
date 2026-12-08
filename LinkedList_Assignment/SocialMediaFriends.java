import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class SocialMediaFriends {
    static class User {
        int id, age;
        String name;
        Set<Integer> friends = new LinkedHashSet<>();
        User next;
        User(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }
    }

    static User head;

    static User find(int id) {
        for (User p = head; p != null; p = p.next) if (p.id == id) return p;
        return null;
    }

    static void addUser(int id, String name, int age) {
        if (find(id) != null) return;
        User n = new User(id, name, age);
        if (head == null) head = n;
        else {
            User p = head;
            while (p.next != null) p = p.next;
            p.next = n;
        }
    }

    static void connect(int a, int b) {
        User x = find(a), y = find(b);
        if (x != null && y != null && a != b) {
            x.friends.add(b);
            y.friends.add(a);
        }
    }

    static void disconnect(int a, int b) {
        User x = find(a), y = find(b);
        if (x != null) x.friends.remove(b);
        if (y != null) y.friends.remove(a);
    }

    static void showFriends(int id) {
        User u = find(id);
        if (u == null) {
            System.out.println("User not found");
            return;
        }
        for (int friendId : u.friends) {
            User f = find(friendId);
            if (f != null) System.out.println(f.id + " | " + f.name + " | " + f.age);
        }
        System.out.println("Friend count: " + u.friends.size());
    }

    static void mutual(int a, int b) {
        User x = find(a), y = find(b);
        if (x == null || y == null) return;
        for (int id : x.friends) if (y.friends.contains(id)) {
            User f = find(id);
            if (f != null) System.out.println(f.id + " | " + f.name);
        }
    }

    static void search(String key) {
        for (User p = head; p != null; p = p.next)
            if (String.valueOf(p.id).equals(key) || p.name.equalsIgnoreCase(key))
                System.out.println(p.id + " | " + p.name + " | " + p.age);
    }

    static void counts() {
        for (User p = head; p != null; p = p.next)
            System.out.println(p.name + ": " + p.friends.size() + " friends");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1 Add User 2 Add Connection 3 Remove Connection 4 Mutual Friends 5 Show Friends 6 Search User 7 Friend Counts 0 Exit");
            int ch = sc.nextInt();
            if (ch == 0) break;
            if (ch == 1) addUser(sc.nextInt(), sc.next(), sc.nextInt());
            else if (ch == 2) connect(sc.nextInt(), sc.nextInt());
            else if (ch == 3) disconnect(sc.nextInt(), sc.nextInt());
            else if (ch == 4) mutual(sc.nextInt(), sc.nextInt());
            else if (ch == 5) showFriends(sc.nextInt());
            else if (ch == 6) search(sc.next());
            else if (ch == 7) counts();
        }
        sc.close();
    }
}
