import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

public class RecommendationService {
    private final BookGraph graph;
    private final BookBST bookBST;

    public RecommendationService(BookBST bookBST) {
        this.graph = new BookGraph();
        this.bookBST = bookBST;
    }

    // Rekod pinjaman sebagai hubungan User <-> Book.
    public void recordBorrow(String userName, String isbn) {
        if (userName == null || userName.trim().isEmpty()
                || isbn == null || isbn.trim().isEmpty()) {
            return;
        }

        graph.addEdge(
                "U:" + userName.trim(),
                "B:" + isbn.trim()
        );
    }

    // Rekod hubungan Book <-> Category.
    public void addBookCategory(String isbn, String category) {
        if (isbn == null || isbn.trim().isEmpty()
                || category == null || category.trim().isEmpty()) {
            return;
        }

        graph.addEdge(
                "B:" + isbn.trim(),
                "C:" + category.trim()
        );
    }

    // Buang vertex buku daripada graph apabila rekod buku dibuang.
    public void removeBook(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            return;
        }

        graph.removeVertex("B:" + isbn.trim());
    }

    // BFS dari user. Cadangan berada pada jarak 3:
    // User -> Book -> Category -> Book yang berkaitan.
    public List<String> recommendFor(String userName) {
        List<String> recommendations = new ArrayList<String>();

        if (userName == null || userName.trim().isEmpty()) {
            return recommendations;
        }

        String start = "U:" + userName.trim();

        Map<String, Integer> distance = new HashMap<String, Integer>();
        Queue<String> queue = new LinkedList<String>();

        queue.add(start);
        distance.put(start, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            for (String neighbor : graph.getNeighbors(current)) {
                if (!distance.containsKey(neighbor)) {
                    distance.put(
                            neighbor,
                            distance.get(current) + 1
                    );
                    queue.add(neighbor);
                }
            }
        }

        Set<String> myBooks = new HashSet<String>();

        for (Map.Entry<String, Integer> entry : distance.entrySet()) {
            String vertex = entry.getKey();
            int vertexDistance = entry.getValue();

            if (vertexDistance == 1 && vertex.startsWith("B:")) {
                myBooks.add(vertex);
            }
        }

        for (Map.Entry<String, Integer> entry : distance.entrySet()) {
            String vertex = entry.getKey();
            int vertexDistance = entry.getValue();

            if (vertexDistance == 3
                    && vertex.startsWith("B:")
                    && !myBooks.contains(vertex)) {
                recommendations.add(vertex);
            }
        }

        Collections.sort(recommendations);
        return recommendations;
    }

    public void displayRecommendations(String userName) {
        List<String> recommendations = recommendFor(userName);

        if (recommendations.isEmpty()) {
            System.out.println(
                    "Tiada cadangan untuk " + userName + " buat masa ini."
            );
            return;
        }

        for (String vertex : recommendations) {
            String isbn = vertex.substring(2);
            Book book = bookBST.findByIsbn(isbn);

            if (book != null) {
                System.out.println(
                        "- " + book.getTitle() + " (" + isbn + ")"
                );
            } else {
                System.out.println("- " + isbn);
            }
        }
    }

    public void displayGraph() {
        graph.displayGraph();
    }
}