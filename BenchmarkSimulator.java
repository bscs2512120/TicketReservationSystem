import java.util.Random;

public class BenchmarkSimulator {

    public static void runAllBenchmarks() {
        System.out.println("\n--- RUNNING REAL BENCHMARKS ---");
        benchmarkHashTable();
        benchmarkDijkstraScaling();
    }

    public static void benchmarkHashTable() {
        Random r = new Random(42);
        int ops = 10000;
        BookingTable table = new BookingTable();

        long start = System.nanoTime();
        for (int i = 0; i < ops; i++) {
            if (r.nextBoolean()) {
                table.put("BK-" + i, null);
            } else {
                table.get("BK-" + r.nextInt(ops));
            }
        }
        long end = System.nanoTime();
        System.out.printf("10,000 Hash Table put/get operations: %.3f ms (final entries: %d)%n",
            (end - start) / 1_000_000.0, table.size());
    }

    public static void benchmarkDijkstraScaling() {
        System.out.println("\nReal Dijkstra Scaling (with Min-Heap, O((V+E) log V)):");
        int[] sizes = {10, 100, 1000};
        Random r = new Random(42);

        for (int v : sizes) {
            CityGraph g = new CityGraph();
            for (int i = 0; i < v; i++) {
                g.addCity("C" + i);
            }
            // Build connected backbone + extra random edges
            int edgeCount = 0;
            for (int i = 0; i < v - 1; i++) {
                g.addTrip(new Trip("R" + (edgeCount++), "C" + i, "C" + (i + 1), 50 + r.nextInt(200), 1 + r.nextInt(5), 1, 1));
            }
            for (int i = 0; i < v * 2; i++) {
                int src = r.nextInt(v);
                int dst = r.nextInt(v);
                if (src != dst) {
                    g.addTrip(new Trip("R" + (edgeCount++), "C" + src, "C" + dst, 50 + r.nextInt(200), 1 + r.nextInt(5), 1, 1));
                }
            }

            String startCity = "C0";
            String endCity = "C" + (v - 1);

            long start = System.nanoTime();
            ShortestPath.findOptimalRoute(g, startCity, endCity, true, false);
            long end = System.nanoTime();

            System.out.printf("  Graph Size: %4d cities, %4d routes -> %.3f ms%n",
                v, edgeCount, (end - start) / 1_000_000.0);
        }
    }
}
