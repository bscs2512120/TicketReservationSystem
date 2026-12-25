public class Trip {
    public String routeId, source, destination;
    public double cost, duration;
    public CabinGrid seatGrid;
    public VipHeap vipWaitlist = new VipHeap();
    public WaitList regularWaitlist = new WaitList();

    public Trip(String id, String src, String dest, double c, double dur, int r, int cols) {
        routeId = id;
        source = src;
        destination = dest;
        cost = c;
        duration = dur;
        seatGrid = new CabinGrid(r, cols);
    }

    public void addToWaitlist(Passenger p) {
        if (p.isPriorityPassenger()) vipWaitlist.insert(p);
        else regularWaitlist.enqueue(p);
    }

    public Passenger popNextWaitingPassenger() {
        if (!vipWaitlist.isEmpty()) return vipWaitlist.extractMin();
        return regularWaitlist.dequeue();
    }

    public void printWaitlists() {
        System.out.println("VIP / Priority Waitlist (" + vipWaitlist.size() + " waiting):");
        vipWaitlist.printHeap();
        System.out.println("Regular FIFO Waitlist (" + regularWaitlist.size() + " waiting):");
        regularWaitlist.printQueue();
    }
}
