import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVStorage {
    public static void loadRoutesFromCSV(CityGraph graph, String filename) {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("RouteID") || line.trim().isEmpty()) continue;
                String[] data = line.split(",");
                if (data.length == 7) {
                    graph.addTrip(new Trip(
                        data[0].trim(), data[1].trim(), data[2].trim(),
                        Double.parseDouble(data[3].trim()), Double.parseDouble(data[4].trim()),
                        Integer.parseInt(data[5].trim()), Integer.parseInt(data[6].trim())
                    ));
                }
            }
            System.out.println("Routes loaded from " + filename + " (" + graph.allTrips.size() + " routes, " + graph.getCityCount() + " cities).");
        } catch (IOException e) {
            System.out.println("Could not load " + filename + ". File not found.");
        }
    }
}
