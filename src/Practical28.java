import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public class Practical28 {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
    }

    // # задание 1
    public static SortedSet<Integer> task1() {
        HashSet<Integer> source = new HashSet<>();
        source.add(7);
        source.add(2);
        source.add(9);
        source.add(1);
        return new TreeSet<>(source);
    }

    // # задание 2
    public static void task2() {
        Map<String, String> map = createMap();
        int firstNameCount = getSameFirstNameCount(map);
        int lastNameCount = getSameLastNameCount(map);
        if (firstNameCount != 8 || lastNameCount != 0) {
            throw new AssertionError("Map duplicate counters are incorrect");
        }
    }

    public static Map<String, String> createMap() {
        Map<String, String> map = new HashMap<>();
        map.put("Smith", "John");
        map.put("Johnson", "Alice");
        map.put("Brown", "John");
        map.put("Taylor", "Emily");
        map.put("Davis", "Michael");
        map.put("Miller", "Alice");
        map.put("Wilson", "David");
        map.put("Moore", "Emily");
        map.put("Anderson", "Sarah");
        map.put("Thomas", "Sarah");
        return map;
    }

    public static int getSameFirstNameCount() {
        return getSameFirstNameCount(createMap());
    }

    public static int getSameFirstNameCount(Map<String, String> map) {
        return countRepeatedValues(map);
    }

    public static int getSameLastNameCount() {
        return getSameLastNameCount(createMap());
    }

    public static int getSameLastNameCount(Map<String, String> map) {
        return countRepeatedKeys(map);
    }

    // # задание 3
    public static RealHashTable<String> task3() {
        RealHashTable<String> table = new RealHashTable<>(11);
        table.put(0.5, "half");
        table.put(1.25, "one and a quarter");
        table.put(-2.75, "negative");
        if (!"half".equals(table.get(0.5))) {
            throw new AssertionError("Real hash table lookup failed");
        }
        return table;
    }

    private static int countRepeatedValues(Map<String, String> map) {
        Map<String, Integer> counts = new HashMap<>();
        for (String value : map.values()) {
            counts.merge(value, 1, Integer::sum);
        }
        int result = 0;
        for (int count : counts.values()) {
            if (count > 1) {
                result += count;
            }
        }
        return result;
    }

    private static int countRepeatedKeys(Map<String, String> map) {
        Set<String> keys = new HashSet<>();
        int result = 0;
        for (String key : map.keySet()) {
            if (!keys.add(key)) {
                result++;
            }
        }
        return result;
    }

    static final class RealHashTable<V> {
        private final Entry<V>[] buckets;
        private int size;

        @SuppressWarnings("unchecked")
        RealHashTable(int capacity) {
            if (capacity < 1) {
                throw new IllegalArgumentException("Capacity must be positive");
            }
            buckets = (Entry<V>[]) new Entry<?>[capacity];
        }

        void put(double key, V value) {
            validate(key, value);
            int index = hash(key);
            Entry<V> current = buckets[index];
            while (current != null) {
                if (Double.compare(current.key, key) == 0) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }
            buckets[index] = new Entry<>(key, value, buckets[index]);
            size++;
        }

        V get(double key) {
            validateKey(key);
            Entry<V> current = buckets[hash(key)];
            while (current != null) {
                if (Double.compare(current.key, key) == 0) {
                    return current.value;
                }
                current = current.next;
            }
            return null;
        }

        V remove(double key) {
            validateKey(key);
            int index = hash(key);
            Entry<V> current = buckets[index];
            Entry<V> previous = null;
            while (current != null) {
                if (Double.compare(current.key, key) == 0) {
                    if (previous == null) {
                        buckets[index] = current.next;
                    } else {
                        previous.next = current.next;
                    }
                    size--;
                    return current.value;
                }
                previous = current;
                current = current.next;
            }
            return null;
        }

        int size() {
            return size;
        }

        int hash(double key) {
            double fractional = key * 0.6180339887498949;
            fractional -= Math.floor(fractional);
            return (int) (fractional * buckets.length);
        }

        private void validate(double key, V value) {
            validateKey(key);
            if (value == null) {
                throw new IllegalArgumentException("Value must not be null");
            }
        }

        private void validateKey(double key) {
            if (!Double.isFinite(key)) {
                throw new IllegalArgumentException("Key must be finite");
            }
        }

        private static final class Entry<V> {
            private final double key;
            private V value;
            private Entry<V> next;

            private Entry(double key, V value, Entry<V> next) {
                this.key = key;
                this.value = value;
                this.next = next;
            }
        }
    }
}
