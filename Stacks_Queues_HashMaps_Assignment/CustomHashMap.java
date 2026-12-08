import java.util.Scanner;

public class CustomHashMap {
    static class Entry {
        String key;
        int value;
        Entry next;
        Entry(String key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    static class MyHashMap {
        private Entry[] buckets;
        private int size;

        MyHashMap(int capacity) {
            buckets = new Entry[Math.max(1, capacity)];
        }

        private int index(String key) {
            return Math.floorMod(key.hashCode(), buckets.length);
        }

        void put(String key, int value) {
            int i = index(key);
            for (Entry p = buckets[i]; p != null; p = p.next) {
                if (p.key.equals(key)) {
                    p.value = value;
                    return;
                }
            }
            Entry entry = new Entry(key, value);
            entry.next = buckets[i];
            buckets[i] = entry;
            size++;
            if ((double) size / buckets.length > 0.75) resize();
        }

        Integer get(String key) {
            for (Entry p = buckets[index(key)]; p != null; p = p.next)
                if (p.key.equals(key)) return p.value;
            return null;
        }

        boolean remove(String key) {
            int i = index(key);
            Entry p = buckets[i], previous = null;
            while (p != null) {
                if (p.key.equals(key)) {
                    if (previous == null) buckets[i] = p.next;
                    else previous.next = p.next;
                    size--;
                    return true;
                }
                previous = p;
                p = p.next;
            }
            return false;
        }

        private void resize() {
            Entry[] old = buckets;
            buckets = new Entry[old.length * 2];
            size = 0;
            for (Entry entry : old) {
                while (entry != null) {
                    Entry next = entry.next;
                    put(entry.key, entry.value);
                    entry = next;
                }
            }
        }

        void display() {
            for (Entry bucket : buckets)
                for (Entry p = bucket; p != null; p = p.next)
                    System.out.println(p.key + " = " + p.value);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyHashMap map = new MyHashMap(8);
        while (true) {
            System.out.println("1 Insert/Update 2 Retrieve 3 Delete 4 Display 0 Exit");
            int choice = sc.nextInt();
            if (choice == 0) break;
            if (choice == 1) {
                String key = sc.next();
                int value = sc.nextInt();
                map.put(key, value);
            } else if (choice == 2) {
                Integer value = map.get(sc.next());
                System.out.println(value == null ? "Key not found" : "Value: " + value);
            } else if (choice == 3) System.out.println(map.remove(sc.next()) ? "Deleted" : "Key not found");
            else if (choice == 4) map.display();
        }
        sc.close();
    }
}
