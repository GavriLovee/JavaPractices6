import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class hashtab {
    public static void main(String[] args) {
        task1();
        task2();
        System.out.println(task3());
        System.out.println(task4());
    }

    // # задание 1
    public static hashtab task1() {
        hashtab table = hashtabInit();
        hashtabAdd(table, "one", "1");
        hashtabAdd(table, "two", "2");
        if (!"1".equals(hashtabLookup(table, "one"))) {
            throw new AssertionError("Hash table lookup failed");
        }
        return table;
    }

    // # задание 2
    public static hashtab task2() {
        hashtab table = hashtabInit(17);
        for (int i = 0; i < 10; i++) {
            hashtabAdd(table, "key" + i, "value" + i);
        }
        for (int i = 0; i < 10; i++) {
            if (!("value" + i).equals(hashtabLookup(table, "key" + i))) {
                throw new AssertionError("Dictionary entry is missing");
            }
        }
        return table;
    }

    // # задание 3
    public static String task3() {
        hashtab table = task2();
        String found = hashtabLookup(table, "key5");
        boolean deleted = hashtabDelete(table, "key5");
        if (!deleted || hashtabLookup(table, "key5") != null) {
            throw new AssertionError("Hash table deletion failed");
        }
        return found;
    }

    // # задание 4
    public static List<Integer> task4() {
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for (int value : new int[]{8, 3, 10, 1, 7, 4, 9, 2, 6, 5}) {
            queue.add(value);
        }
        List<Integer> extracted = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            extracted.add(queue.remove());
        }
        return extracted;
    }

    private final Bucket[] buckets;
    private int size;

    private hashtab(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        buckets = new Bucket[capacity];
    }

    public static hashtab hashtabInit() {
        return hashtabInit(16);
    }

    public static hashtab hashtabInit(int capacity) {
        return new hashtab(capacity);
    }

    public static int hashtabHash(hashtab table, String key) {
        if (table == null || key == null) {
            throw new IllegalArgumentException("Table and key are required");
        }
        return Math.floorMod(key.hashCode(), table.buckets.length);
    }

    public static void hashtabAdd(hashtab table, String key, String value) {
        if (table == null || key == null || value == null) {
            throw new IllegalArgumentException("Table, key and value are required");
        }
        int index = hashtabHash(table, key);
        Bucket current = table.buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        table.buckets[index] = new Bucket(key, value, table.buckets[index]);
        table.size++;
    }

    public static String hashtabLookup(hashtab table, String key) {
        if (table == null || key == null) {
            return null;
        }
        Bucket current = table.buckets[hashtabHash(table, key)];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public static boolean hashtabDelete(hashtab table, String key) {
        if (table == null || key == null) {
            return false;
        }
        int index = hashtabHash(table, key);
        Bucket current = table.buckets[index];
        Bucket previous = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    table.buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                table.size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    private static final class Bucket {
        private final String key;
        private String value;
        private Bucket next;

        private Bucket(String key, String value, Bucket next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }
}
