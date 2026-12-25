public class BookingManager {
    public CityGraph graph;
    public BookingTable bookings = new BookingTable();
    private int idCounter = 1000;
    private long timeCounter = 0;

    public BookingManager(CityGraph g) {
        this.graph = g;
    }

    public void bookSingleLeg(String routeId, String name, int priority) {
        bookSingleLeg(routeId, name, priority, -1, -1, true);
    }

    public void bookSingleLeg(String routeId, String name, int priority, int chosenRow, int chosenCol, boolean printMsg) {
        Trip trip = graph.getTrip(routeId);
        if (trip == null) {
            if (printMsg) System.out.println("Trip " + routeId + " not found.");
            return;
        }

        Passenger p = new Passenger(name, priority, ++timeCounter);

        if (!trip.seatGrid.isFull()) {
            int row, col;
            if (chosenRow >= 0 && chosenCol >= 0) {
                if (!trip.seatGrid.isValidSeat(chosenRow, chosenCol)) {
                    if (printMsg) System.out.println("Invalid seat. Use rows 0-" + (trip.seatGrid.rows - 1) + " and cols 0-" + (trip.seatGrid.cols - 1) + ".");
                    return;
                }
                if (!trip.seatGrid.isSeatFree(chosenRow, chosenCol)) {
                    if (printMsg) System.out.println("Seat R" + chosenRow + "C" + chosenCol + " is already booked.");
                    return;
                }
                row = chosenRow;
                col = chosenCol;
            } else {
                int[] seat = trip.seatGrid.getFreeSeat();
                row = seat[0];
                col = seat[1];
            }

            String bId = "BK-" + (++idCounter);
            Booking b = new Booking(bId, p, trip, row, col);
            trip.seatGrid.assignSeat(row, col, b);
            bookings.put(bId, b);
            if (printMsg) System.out.println("Booked: " + b);
        } else {
            trip.addToWaitlist(p);
            if (printMsg) System.out.println("Flight Full. " + name + " added to " + (p.isPriorityPassenger() ? "VIP Min-Heap" : "Regular FIFO") + " waitlist.");
        }
    }

    public void bookMultiLegJourney(MyArrayList<Trip> path, String name, int priority) {
        if (path == null || path.size() == 0) {
            System.out.println("No journey to book.");
            return;
        }
        System.out.println("\nBooking " + path.size() + "-leg journey for " + name + "...");
        for (int i = 0; i < path.size(); i++) {
            bookSingleLeg(path.get(i).routeId, name, priority, -1, -1, true);
        }
    }

    public void cancelBooking(String bId) {
        Booking b = bookings.remove(bId.trim().toUpperCase());
        if (b == null) {
            System.out.println("Booking " + bId + " not found.");
            return;
        }

        b.trip.seatGrid.releaseSeat(b.row, b.col);
        System.out.println("Canceled: " + b.bookingId + " on " + b.trip.routeId + ". Seat R" + b.row + "C" + b.col + " freed.");

        Passenger next = b.trip.popNextWaitingPassenger();
        if (next != null) {
            String newId = "BK-" + (++idCounter);
            Booking newB = new Booking(newId, next, b.trip, b.row, b.col);
            b.trip.seatGrid.assignSeat(b.row, b.col, newB);
            bookings.put(newId, newB);
            System.out.println("Waitlist Promotion! " + next + " got Seat R" + b.row + "C" + b.col + " -> ID: " + newId);
        }
    }

    public Booking lookupBooking(String bId) {
        return bookings.get(bId.trim().toUpperCase());
    }
}
