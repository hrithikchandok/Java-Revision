import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

// 1. SINGLETON PATTERN
// Using an enum is the safest way to create a Singleton in Java.
// It guarantees only one instance of CacheManager will ever exist.
enum CacheManager {
    INSTANCE;

    // 2. CACHE ENTRY STRUCTURE
    // A 'record' is a lightweight, immutable class. It stores the data (value)
    // and the exact time it should die (expiry).
    private record CacheEntry(String value, Instant expiry) {
        boolean isExpired() {
            // Returns true if an expiry exists AND the current time has passed it.
            return expiry != null && Instant.now().isAfter(expiry);
        }
    }

    // 3. THREAD-SAFE STORAGE
    // A ConcurrentHashMap ensures that if multiple threads try to read/write
    // at the same time, the program won't crash or corrupt the data.
    private final ConcurrentHashMap<String, CacheEntry> cache = new ConcurrentHashMap<>();

    // 4. PUT WITH EXPIRY
    public void put(String key, String value, long ttlSeconds) {
        // Calculate the future timestamp when this item should expire
        Instant expiry = ttlSeconds > 0
                ? Instant.now().plusSeconds(ttlSeconds)
                : null;
        cache.put(key, new CacheEntry(value, expiry));
    }

    // 5. PUT WITHOUT EXPIRY
    // Overloaded method: Defaults to 0, meaning it will live forever.
    public void put(String key, String value) {
        put(key, value, 0);
    }

    // 6. GET (LAZY EVICTION)
    public String get(String key) {
        CacheEntry entry = cache.get(key);
        if (entry == null) return null; // Item doesn't exist

        if (entry.isExpired()) {
            // "Lazy eviction": We only delete the expired item when someone tries to look at it.
            cache.remove(key);
            return null;
        }
        return entry.value();
    }

    // 7. REMOVE
    public void remove(String key) {
        cache.remove(key);
    }

    // 8. SIZE (WITH CLEANUP)
    public int size() {
        // Before counting, actively scan the map and delete everything that has expired.
        cache.entrySet().removeIf(e -> e.getValue().isExpired());
        return cache.size();
    }
}

// --- Main ---
public class Main {
    public static void main(String[] args) {
        // Both variables point to the exact same CacheManager memory address
        CacheManager cache1 = CacheManager.INSTANCE;
        CacheManager cache2 = CacheManager.INSTANCE;

        System.out.println("Same instance? " + (cache1 == cache2)); // true

        // Component A saves data into the shared cache
        cache1.put("user:42", "{name: 'Alice'}", 5); // Dies in 5 seconds
        cache1.put("config:theme", "dark");          // Lives forever

        // Component B reads data from the shared cache
        System.out.println("user:42 = " + cache2.get("user:42"));       // {name: 'Alice'}
        System.out.println("config:theme = " + cache2.get("config:theme")); // dark
        System.out.println("Cache size: " + cache2.size());              // 2
    }
}