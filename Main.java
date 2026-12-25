import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CityGraph graph = new CityGraph();
        CSVStorage.loadRoutesFromCSV(graph, "routes.csv");
        BookingManager sys = new BookingManager(graph);
        loadSampleBookings(sys);
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== BUS & AIRLINE TICKET RESERVATION SYSTEM ===");
            System.out.println("1. View Seat Map & Waitlist   2. Book Ticket           3. Cancel Ticket");
            System.out.println("4. Lookup Ticket              5. Find & Book Route     6. Run Benchmarks");
            System.out.println("7. List All Routes            0. Exit");
            int choice = readInt(sc, "Select: ");

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            if (choice == 1) {
                System.out.print("Enter Route Number (e.g., 101): FL-");
                String rId = "FL-" + sc.nextLine().trim();
                Trip r = graph.getTrip(rId);
                if (r != null) {
                    System.out.println("\nRoute " + r.routeId + ": " + r.source + " -> " + r.destination +
                                       " ($" + r.cost + ", " + r.duration + " hrs)");
                    r.seatGrid.printSeatMap();
                    r.printWaitlists();
                } else {
                    System.out.println("Trip " + rId + " not found.");
                }
            } else if (choice == 2) {
                System.out.print("Enter Route Number (e.g., 101): FL-");
                String rId = "FL-" + sc.nextLine().trim();
                Trip r = graph.getTrip(rId);
                if (r == null) {
                    System.out.println("Trip " + rId + " not found.");
                    continue;
                }
                System.out.print("Passenger Name: ");
                String name = sc.nextLine().trim();
                int prio = readInt(sc, "Priority (1=VIP, 2=Frequent Flyer, 3=Regular): ");
                if (prio < 1 || prio > 3) prio = 3;

                if (!r.seatGrid.isFull()) {
                    System.out.print("Choose specific seat? (y/n): ");
                    String manual = sc.nextLine().trim();
                    if (manual.equalsIgnoreCase("y")) {
                        r.seatGrid.printSeatMap();
                        int row = readInt(sc, "Enter Row (0-" + (r.seatGrid.rows - 1) + "): ");
                        int col = readInt(sc, "Enter Col (0-" + (r.seatGrid.cols - 1) + "): ");
                        sys.bookSingleLeg(rId, name, prio, row, col, true);
                    } else {
                        sys.bookSingleLeg(rId, name, prio);
                    }
                } else {
                    sys.bookSingleLeg(rId, name, prio);
                }
            } else if (choice == 3) {
                System.out.print("Booking ID to cancel (e.g., BK-1001): ");
                sys.cancelBooking(sc.nextLine());
            } else if (choice == 4) {
                System.out.print("Booking ID to find (e.g., BK-1001): ");
                Booking b = sys.lookupBooking(sc.nextLine());
                System.out.println(b != null ? b : "Booking not found.");
            } else if (choice == 5) {
                System.out.print("Source City: ");
                String src = sc.nextLine().trim();
                System.out.print("Destination City: ");
                String dest = sc.nextLine().trim();
                int opt = readInt(sc, "Optimize by (1 = Cheapest, 2 = Fastest): ");
                boolean cheapest = (opt != 2);

                MyArrayList<Trip> path = ShortestPath.findOptimalRoute(graph, src, dest, cheapest, true);
                if (path != null && path.size() > 0) {
                    System.out.print("\nBook this entire " + path.size() + "-leg journey? (y/n): ");
                    if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                        System.out.print("Passenger Name: ");
                        String name = sc.nextLine().trim();
                        int prio = readInt(sc, "Priority (1=VIP, 2=Frequent Flyer, 3=Regular): ");
                        if (prio < 1 || prio > 3) prio = 3;
                        sys.bookMultiLegJourney(path, name, prio);
                    }
                }
            } else if (choice == 6) {
                BenchmarkSimulator.runAllBenchmarks();
            } else if (choice == 7) {
                graph.printAllRoutes();
            } else {
                System.out.println("Invalid Selection. Enter a number from 0 to 7.");
            }
        }
        sc.close();
    }

    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static void loadSampleBookings(BookingManager sys) {
        // Pre-allocate 18 sample bookings quietly on startup (BK-1001 to BK-1018)
        sys.bookSingleLeg("FL-101", "Ali", 3, -1, -1, false);
        sys.bookSingleLeg("FL-101", "Sara", 1, -1, -1, false);
        sys.bookSingleLeg("FL-101", "Bilal", 3, -1, -1, false);
        sys.bookSingleLeg("FL-101", "Hina", 3, -1, -1, false);
        sys.bookSingleLeg("FL-101", "Hamza", 1, -1, -1, false);
        sys.bookSingleLeg("FL-101", "Zainab", 3, -1, -1, false);

        sys.bookSingleLeg("FL-102", "Ayesha", 1, -1, -1, false);
        sys.bookSingleLeg("FL-102", "Omar", 3, -1, -1, false);
        sys.bookSingleLeg("FL-102", "Tariq", 3, -1, -1, false);

        sys.bookSingleLeg("FL-103", "Saad", 1, -1, -1, false);
        sys.bookSingleLeg("FL-103", "Maham", 3, -1, -1, false);
        sys.bookSingleLeg("FL-103", "Kamran", 3, -1, -1, false);

        sys.bookSingleLeg("FL-104", "Fatima", 1, -1, -1, false);
        sys.bookSingleLeg("FL-104", "Imran", 3, -1, -1, false);

        sys.bookSingleLeg("FL-105", "Usman", 3, -1, -1, false);
        sys.bookSingleLeg("FL-105", "Nida", 1, -1, -1, false);

        sys.bookSingleLeg("FL-106", "Danish", 3, -1, -1, false);
        sys.bookSingleLeg("FL-110", "Sana", 1, -1, -1, false);

        System.out.println("Loaded 18 pre-allocated sample bookings (BK-1001 to BK-1018).");
    }
}
