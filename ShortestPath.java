public class ShortestPath {

    // Small internal min-heap for Dijkstra O((V+E) log V)
    static class CityNode {
        int cityIndex;
        double dist;
        CityNode(int cityIndex, double dist) {
            this.cityIndex = cityIndex;
            this.dist = dist;
        }
    }

    static class MinHeap {
        private CityNode[] heap;
        private int size = 0;

        MinHeap(int capacity) {
            heap = new CityNode[Math.max(16, capacity)];
        }

        void insert(CityNode node) {
            if (size == heap.length) {
                CityNode[] bigger = new CityNode[heap.length * 2];
                for (int i = 0; i < size; i++) bigger[i] = heap[i];
                heap = bigger;
            }
            heap[size] = node;
            int curr = size++;
            while (curr > 0) {
                int parent = (curr - 1) / 2;
                if (heap[curr].dist < heap[parent].dist) {
                    CityNode tmp = heap[curr];
                    heap[curr] = heap[parent];
                    heap[parent] = tmp;
                    curr = parent;
                } else {
                    break;
                }
            }
        }

        CityNode extractMin() {
            if (size == 0) return null;
            CityNode min = heap[0];
            heap[0] = heap[--size];
            int curr = 0;
            while (2 * curr + 1 < size) {
                int left = 2 * curr + 1;
                int right = 2 * curr + 2;
                int smallest = left;
                if (right < size && heap[right].dist < heap[left].dist) {
                    smallest = right;
                }
                if (heap[smallest].dist < heap[curr].dist) {
                    CityNode tmp = heap[curr];
                    heap[curr] = heap[smallest];
                    heap[smallest] = tmp;
                    curr = smallest;
                } else {
                    break;
                }
            }
            return min;
        }

        boolean isEmpty() {
            return size == 0;
        }
    }

    public static MyArrayList<Trip> findOptimalRoute(CityGraph graph, String start, String end, boolean cheapest, boolean printOutput) {
        int n = graph.getCityCount();
        if (n == 0) return null;

        int startIdx = graph.getCityIndex(start);
        int endIdx = graph.getCityIndex(end);

        if (startIdx == -1 || endIdx == -1) {
            if (printOutput) System.out.println("City not found. Check spelling or view Option 7 for available cities.");
            return null;
        }

        double[] dist = new double[n];
        int[] prevCityIdx = new int[n];
        Trip[] prevTrip = new Trip[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Double.MAX_VALUE;
            prevCityIdx[i] = -1;
        }

        dist[startIdx] = 0;
        MinHeap pq = new MinHeap(n);
        pq.insert(new CityNode(startIdx, 0));

        while (!pq.isEmpty()) {
            CityNode current = pq.extractMin();
            int u = current.cityIndex;
            if (visited[u]) continue;
            visited[u] = true;
            if (u == endIdx) break;

            String uName = graph.cities.get(u);
            MyArrayList<Trip> edges = graph.getOutgoingTrips(uName);
            for (int e = 0; e < edges.size(); e++) {
                Trip edge = edges.get(e);
                int v = graph.getCityIndex(edge.destination);
                if (v != -1 && !visited[v]) {
                    double weight = cheapest ? edge.cost : edge.duration;
                    if (dist[u] + weight < dist[v]) {
                        dist[v] = dist[u] + weight;
                        prevCityIdx[v] = u;
                        prevTrip[v] = edge;
                        pq.insert(new CityNode(v, dist[v]));
                    }
                }
            }
        }

        if (dist[endIdx] == Double.MAX_VALUE) {
            if (printOutput) System.out.println("No route found from " + start + " to " + end + ".");
            return null;
        }

        // Reconstruct path from end -> start
        MyArrayList<Trip> reversed = new MyArrayList<>();
        int curr = endIdx;
        while (curr != startIdx) {
            reversed.add(prevTrip[curr]);
            curr = prevCityIdx[curr];
        }

        MyArrayList<Trip> path = new MyArrayList<>();
        for (int i = reversed.size() - 1; i >= 0; i--) {
            path.add(reversed.get(i));
        }

        if (printOutput) {
            System.out.println("\n=== Optimal Multi-Leg Route (" + (cheapest ? "CHEAPEST" : "FASTEST") + ") ===");
            System.out.printf("Total %s: %s%.1f%s%n",
                cheapest ? "Cost" : "Duration",
                cheapest ? "$" : "",
                dist[endIdx],
                cheapest ? "" : " hrs");
            for (int i = 0; i < path.size(); i++) {
                Trip t = path.get(i);
                System.out.printf("  Leg %d: %s (%s -> %s | $%.1f | %.1f hrs | %d seats free)%n",
                    i + 1, t.routeId, t.source, t.destination, t.cost, t.duration, t.seatGrid.getAvailableSeats());
            }
        }

        return path;
    }
}
