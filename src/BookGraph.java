import java.util.*;

public class BookGraph {
    private Map<String, List<String>> adjacencyList;   // vertex -> senarai jiran

    public BookGraph() {
        this.adjacencyList = new HashMap<>();
    }

    public void addVertex(String vertex) {
        adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    // Hubungan TANPA arah: simpan dua hala
    public void addEdge(String a, String b) {
        addVertex(a);
        addVertex(b);
        adjacencyList.get(a).add(b);
        adjacencyList.get(b).add(a);
    }

    public List<String> getNeighbors(String vertex) {
        return adjacencyList.getOrDefault(vertex, new ArrayList<>());
    }

    public void displayGraph() {
        for (String vertex : new TreeSet<>(adjacencyList.keySet())) {  // TreeSet: paparan teratur
            System.out.println(vertex + " -> " + adjacencyList.get(vertex));
        }
    }
}