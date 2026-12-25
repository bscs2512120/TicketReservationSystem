public class Booking {
    public String bookingId;
    public Passenger passenger;
    public Trip trip;
    public int row, col;

    public Booking(String id, Passenger p, Trip t, int row, int col) {
        this.bookingId = id;
        this.passenger = p;
        this.trip = t;
        this.row = row;
        this.col = col;
    }

    public String getBookingId() { return bookingId; }
    public Trip getTrip() { return trip; }

    public String toString() {
        return bookingId + " | " + passenger + " | Seat R" + row + "C" + col +
               " | " + trip.routeId + " (" + trip.source + " -> " + trip.destination + ")";
    }
}
