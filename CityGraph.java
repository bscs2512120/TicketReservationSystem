public class CityGraph {
    public MyArrayList<String> cities = new MyArrayList<>();
    public MyArrayList<Trip> allTrips = new MyArrayList<>();

    public void addCity(String city) {
        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).equalsIgnoreCase(city)) return;
        }
        cities.add(city);
    }

    public void addTrip(Trip edge) {
        addCity(edge.source);
        addCity(edge.destination);
        allTrips.add(edge);
    }

    public Trip getTrip(String id) {
        for (int i = 0; i < allTrips.size(); i++) {
            if (allTrips.get(i).routeId.equalsIgnoreCase(id)) return allTrips.get(i);
        }
        return null;
    }

    public MyArrayList<Trip> getOutgoingTrips(String city) {
        MyArrayList<Trip> outgoing = new MyArrayList<>();
        for (int i = 0; i < allTrips.size(); i++) {
            if (allTrips.get(i).source.equalsIgnoreCase(city)) {
                outgoing.add(allTrips.get(i));
            }
        }
        return outgoing;
    }

    public int getCityIndex(String city) {
        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i).equalsIgnoreCase(city)) return i;
        }
        return -1;
    }

    public int getCityCount() {
        return cities.size();
    }

    public void printAllRoutes() {
        System.out.println("\n=== AVAILABLE ROUTES (" + allTrips.size() + " routes across " + cities.size() + " cities) ===");
        System.out.printf("%-8s %-13s %-13s %-9s %-10s %-10s%n", "RouteID", "From", "To", "Cost", "Duration", "Seats Free");
        System.out.println("------------------------------------------------------------------");
        for (int i = 0; i < allTrips.size(); i++) {
            Trip t = allTrips.get(i);
            System.out.printf("%-8s %-13s %-13s $%-8.1f %-6.1f hrs %d/%d%n",
                t.routeId, t.source, t.destination, t.cost, t.duration,
                t.seatGrid.getAvailableSeats(), (t.seatGrid.rows * t.seatGrid.cols));
        }
    }
}
