public class WaitList {
    class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; }
    }

    private Node front, rear;
    private int size = 0;

    public void enqueue(Passenger p) {
        Node newNode = new Node(p);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        size++;
    }

    public Passenger dequeue() {
        if (front == null) return null;
        Passenger p = front.data;
        front = front.next;
        if (front == null) rear = null;
        size--;
        return p;
    }

    public boolean isEmpty() { return front == null; }
    public int size() { return size; }

    public void printQueue() {
        if (front == null) {
            System.out.println("  (empty)");
            return;
        }
        Node curr = front;
        int pos = 1;
        while (curr != null) {
            System.out.println("  " + pos + ". " + curr.data);
            curr = curr.next;
            pos++;
        }
    }
}
