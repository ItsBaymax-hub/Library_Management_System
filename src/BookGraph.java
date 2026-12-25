import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class BookGraph {
    private final Map<String, List<String>> adjacencyList;

    public BookGraph() {
        adjacencyList = new HashMap<>();
    }

    public void addVertex(String vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<String>());
    }

    // Edge tanpa arah: hubungan disimpan pada kedua-dua vertex.
    public void addEdge(String first, String second) {
        addVertex(first);
        addVertex(second);

        if (!adjacencyList.get(first).contains(second)) {
            adjacencyList.get(first).add(second);
        }

        if (!adjacencyList.get(second).contains(first)) {
            adjacencyList.get(second).add(first);
        }
    }

    public List<String> getNeighbors(String vertex) {
        List<String> neighbors = adjacencyList.get(vertex);

        if (neighbors == null) {
            return new ArrayList<String>();
        }

        return new ArrayList<String>(neighbors);
    }

    // Buang vertex dan semua edge yang bersambung kepadanya.
    public boolean removeVertex(String vertex) {
        List<String> neighbors = adjacencyList.remove(vertex);

        if (neighbors == null) {
            return false;
        }

        for (String neighbor : neighbors) {
            List<String> neighborList = adjacencyList.get(neighbor);

            if (neighborList != null) {
                neighborList.remove(vertex);
            }
        }

        return true;
    }

    public void displayGraph() {
        if (adjacencyList.isEmpty()) {
            System.out.println("Graph kosong.");
            return;
        }

        for (String vertex : new TreeSet<String>(adjacencyList.keySet())) {
            System.out.println(vertex + " -> " + adjacencyList.get(vertex));
        }
    }
}