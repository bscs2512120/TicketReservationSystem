public class VipHeap {
    private Passenger[] heap = new Passenger[100];
    private int size = 0;

    public void insert(Passenger p) {
        if (size == heap.length) return;
        heap[size] = p;
        int current = size;
        size++;
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (heap[current].compareTo(heap[parent]) < 0) {
                Passenger temp = heap[current];
                heap[current] = heap[parent];
                heap[parent] = temp;
                current = parent;
            } else {
                break;
            }
        }
    }

    public Passenger extractMin() {
        if (size == 0) return null;
        Passenger vip = heap[0];
        heap[0] = heap[size - 1];
        size--;
        int current = 0;
        while (2 * current + 1 < size) {
            int left = 2 * current + 1;
            int right = 2 * current + 2;
            int smallest = left;
            if (right < size && heap[right].compareTo(heap[left]) < 0) {
                smallest = right;
            }
            if (heap[smallest].compareTo(heap[current]) < 0) {
                Passenger temp = heap[current];
                heap[current] = heap[smallest];
                heap[smallest] = temp;
                current = smallest;
            } else {
                break;
            }
        }
        return vip;
    }

    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }

    public void printHeap() {
        if (size == 0) {
            System.out.println("  (empty)");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("  " + (i + 1) + ". " + heap[i]);
        }
    }
}
