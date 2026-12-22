public class SortingSearchDemo {
    public static void main(String[] args) {
        // Input yang sama digunakan untuk kedua-dua algoritma.
        Book[] originalBooks = {
            new Book("978003", "Algorithms", "C. Author"),
            new Book("978001", "Data Structures", "A. Author"),
            new Book("978004", "Computer Systems", "D. Author"),
            new Book("978002", "Java Basics", "B. Author")
        };

        // Salin array supaya setiap algoritma bermula dengan input sama.
        Book[] bubbleBooks = originalBooks.clone();
        Book[] insertionBooks = originalBooks.clone();

        System.out.println("=== Bubble Sort: ISBN menaik ===");
        BookSortingSearching.bubbleSort(bubbleBooks);
        BookSortingSearching.displayBooks(bubbleBooks);

        System.out.println("\n=== Insertion Sort: ISBN menaik ===");
        BookSortingSearching.insertionSort(insertionBooks);
        BookSortingSearching.displayBooks(insertionBooks);

        System.out.println("\n=== Binary Search ===");
        String isbnToFind = "978002";

        // Binary Search memerlukan data yang telah disusun.
        BookSortingSearching.insertionSort(insertionBooks);

        int index = BookSortingSearching.binarySearchByIsbn(
                insertionBooks,
                isbnToFind
        );

        if (index == -1) {
            System.out.println("Buku ISBN " + isbnToFind + " tidak ditemui.");
        } else {
            System.out.println("Buku ditemui: " + insertionBooks[index]);
        }
    }
}