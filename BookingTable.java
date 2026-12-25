public class BookingTable {
    class HashNode {
        String bookingId;
        Booking booking;
        HashNode next;
        HashNode(String id, Booking b) {
            bookingId = id;
            booking = b;
        }
    }

    private HashNode[] buckets = new HashNode[100];
    private int size = 0;

    private int hash(String id) {
        return Math.abs(id.hashCode()) % buckets.length;
    }

    private void resize() {
        HashNode[] oldBuckets = buckets;
        buckets = new HashNode[oldBuckets.length * 2];
        size = 0;
        for (int i = 0; i < oldBuckets.length; i++) {
            HashNode current = oldBuckets[i];
            while (current != null) {
                put(current.bookingId, current.booking);
                current = current.next;
            }
        }
    }

    public void put(String id, Booking b) {
        if ((double) size / buckets.length > 0.75) {
            resize();
        }
        int index = hash(id);
        HashNode current = buckets[index];
        while (current != null) {
            if (current.bookingId.equals(id)) {
                current.booking = b; // Prevent duplicate node for same ID
                return;
            }
            current = current.next;
        }
        HashNode newNode = new HashNode(id, b);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;
    }

    public Booking get(String id) {
        int index = hash(id);
        HashNode current = buckets[index];
        while (current != null) {
            if (current.bookingId.equals(id)) return current.booking;
            current = current.next;
        }
        return null;
    }

    public Booking remove(String id) {
        int index = hash(id);
        HashNode current = buckets[index];
        HashNode prev = null;
        while (current != null) {
            if (current.bookingId.equals(id)) {
                if (prev == null) buckets[index] = current.next;
                else prev.next = current.next;
                size--;
                return current.booking;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(String id) {
        return get(id) != null;
    }

    public int size() { return size; }
}
