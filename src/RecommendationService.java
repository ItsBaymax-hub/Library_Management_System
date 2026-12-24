import java.util.*;

public class RecommendationService {
    private BookGraph graph;
    private BookBST bookBST;

    public RecommendationService(BookBST bookBST) {
        this.graph = new BookGraph();
        this.bookBST = bookBST;
    }

    // Rekod pinjaman -> membina hubungan User dan Book
    public void recordBorrow(String userName, String isbn) {
        graph.addEdge("U:" + userName, "B:" + isbn);
    }

    // Rekod kategori -> membina hubungan Book dan Category (syarat 3.4)
    public void addBookCategory(String isbn, String category) {
        graph.addEdge("B:" + isbn, "C:" + category);
    }

    // ===== BFS dari pengguna -> senarai cadangan =====
    public List<String> recommendFor(String userName) {
        String start = "U:" + userName;
        Map<String, Integer> distance = new HashMap<>();
        Queue<String> queue = new LinkedList<>();
        queue.add(start);
        distance.put(start, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            for (String neighbor : graph.getNeighbors(current)) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(neighbor, distance.get(current) + 1);
                    queue.add(neighbor);
                }
            }
        }

        // Buku yang sudah dipinjam pengguna (jarak 1)
        Set<String> myBooks = new HashSet<>();
        for (String v : distance.keySet()) {
            if (distance.get(v) == 1) {
                myBooks.add(v);
            }
        }

        // Cadangan = buku pada jarak 3 (melalui pengguna lain atau kategori sama)
        List<String> recommendations = new ArrayList<>();
        for (String v : distance.keySet()) {
            if (distance.get(v) == 3 && v.startsWith("B:") && !myBooks.contains(v)) {
                recommendations.add(v);
            }
        }
        Collections.sort(recommendations);
        return recommendations;
    }

    public void displayRecommendations(String userName) {
        List<String> recs = recommendFor(userName);
        if (recs.isEmpty()) {
            System.out.println("Tiada cadangan untuk " + userName + " buat masa ini.");
            return;
        }
        for (String vertex : recs) {
            String isbn = vertex.substring(2);
            Book book = bookBST.findByIsbn(isbn);
            System.out.println("- " + (book != null
                ? book.getTitle() + " (" + isbn + ")" : isbn));
        }
    }

    public void displayGraph() {
        graph.displayGraph();
    }
}
