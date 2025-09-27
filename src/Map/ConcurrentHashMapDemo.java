package Map;

import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapDemo {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();

        // HashMap Concurrency Notes
//
// Java 7
// - Segment-based locking → 16 segments (smaller hashmaps).
// - Only the segment being written to / read from is locked.
// - Read: No lock required (unless a write is happening on the same segment).
// - Write: Requires lock.
//
// Java 8
// - No segmentation.
// - Uses Compare-And-Swap (CAS) → lock-free except during resizing or collisions.
// - Example flow:
//   - Thread A sees x = 45.
//   - Thread A tries to update x → 50.
//   - If x is still 45, update succeeds.
//   - If not, retry until success.
//
// Thread-safe & Sorted Map
// → Use ConcurrentSkipListMap


    }
}
