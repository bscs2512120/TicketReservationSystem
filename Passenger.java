public class Passenger {
    public String name;
    public int priority; // 1 = VIP, 2 = Frequent Flyer, 3 = Regular
    public long arrivalTime;

    public Passenger(String name, int priority, long arrivalTime) {
        this.name = name;
        this.priority = priority;
        this.arrivalTime = arrivalTime;
    }

    public boolean isPriorityPassenger() {
        return this.priority < 3;
    }

    public int compareTo(Passenger other) {
        if (this.priority != other.priority) {
            return Integer.compare(this.priority, other.priority);
        }
        return Long.compare(this.arrivalTime, other.arrivalTime);
    }

    public String toString() {
        String label = (priority == 1) ? "VIP" : (priority == 2) ? "Frequent" : "Regular";
        return name + " [" + label + "]";
    }
}
