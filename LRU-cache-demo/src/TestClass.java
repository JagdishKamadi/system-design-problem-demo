public class TestClass {
    public static void main(String[] args) {
        LRUCache<String, Integer> lruCache = new LRUCache<>(3);
        lruCache.put("Jack", 21);
        lruCache.put("Joy", 22);
        lruCache.put("Justin", 23);
        System.out.println("Current map : " + lruCache);
        // Add one more entry.
        lruCache.put("Jenny", 24);
        // "Jack" is evicted because capacity exceeds 3 and it is the least recently used.
        System.out.println("After adding map : " + lruCache);
        lruCache.get("Joy"); // Access "Joy" so it becomes recently used.
        lruCache.put("Johny", 25);
        // "Justin" is now the least recently used, so it gets evicted.
        System.out.println("After adding map : " + lruCache);
    }
}
