# Bus & Airline Ticket Reservation System (Java)

A console-based **Bus and Airline Ticket Reservation System** built completely in **Java** using **custom data structures from scratch**—no built-in Java collection libraries (`ArrayList`, `HashMap`, `PriorityQueue`, etc.) are used.

---

## Features

- **15-City Route Network (`routes.csv`)**: Dynamically loads 25 directed routes (`FL-101` to `FL-125`) across 15 domestic and international cities with `10 × 2` (20-seat) cabin layouts.
- **2D Cabin Seat Map & Manual Selection**: Visually displays booked (`[XX]`) and free (`[ O]`) seats. Users can either pick a specific row/column or let the system auto-assign the next available seat.
- **Priority & Regular Waitlists**: When a trip is full, VIP/Frequent Flyer passengers enter a custom **Binary Min-Heap** (`VipHeap`) and Regular passengers enter a **FIFO Linked-Node Queue** (`WaitList`). Cancellations automatically promote the highest-priority waiting passenger.
- **Instant Booking Lookup**: Uses a custom **Hash Table** (`BookingTable`) with separate chaining and automatic resizing (load factor > `0.75`) for $O(1)$ average-time lookups, insertions, and cancellations.
- **Multi-Leg Optimal Routing (Dijkstra's Algorithm)**: Computes the **cheapest** or **fastest** route between any two cities using a custom **Min-Heap** (`ShortestPath`), with the option to book the entire multi-leg journey at once.
- **Real Performance Benchmarks**: `BenchmarkSimulator` uses `System.nanoTime()` to measure 10,000 random Hash Table `put`/`get` operations and real Dijkstra scaling across graphs of 10, 100, and 1,000 cities.
- **Pre-Allocated Sample Data**: Automatically loads 18 sample bookings (`BK-1001` to `BK-1018`) on startup for immediate testing without requiring extra CSV files.
- **Crash-Resistant CLI**: Hardcoded `FL-` route prefix, case-insensitive city/route matching, and safe integer input validation.

---

## Custom Data Structures Used

| Class | Data Structure | Purpose | Complexity |
| :--- | :--- | :--- | :--- |
| `MyArrayList` | Dynamic Array | Stores cities, routes, and multi-leg paths | $O(1)$ amortized append |
| `CabinGrid` | 2D Array | Maps seats by row and column | $O(1)$ direct access |
| `WaitList` | FIFO Linked-Node Queue | Regular passenger waitlist | $O(1)$ enqueue / dequeue |
| `VipHeap` | Binary Min-Heap | Priority (VIP / Frequent Flyer) waitlist | $O(\log n)$ insert / extract |
| `BookingTable` | Hash Table (Separate Chaining) | Fast booking lookup & cancellation | $O(1)$ average |
| `CityGraph` & `ShortestPath` | Directed Graph + Min-Heap | Dijkstra's shortest/cheapest path | $O((V + E)\log V)$ |

---

## How to Compile & Run

1. Make sure all `.java` files and `routes.csv` are in the same folder.
2. Open a terminal inside that folder and run:

```bash
javac *.java
java Main
