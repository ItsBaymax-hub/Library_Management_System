import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    private static final BookLinkedList inventory = new BookLinkedList();
    private static final BookBST bookIndex = new BookBST();
    private static final BorrowQueue borrowQueue = new BorrowQueue();

    private static final RecommendationService recommendationService =
            new RecommendationService(bookIndex);

    public static void main(String[] args) {
        addSampleBooks();
        runMenu();
    }

    private static void addSampleBooks() {
        addBookToSystem(
                new Book("978001", "Data Structures", "A. Author"),
                "Computing");

        addBookToSystem(
                new Book("978002", "Java Basics", "B. Author"),
                "Computing");

        addBookToSystem(
                new Book("978003", "Algorithms", "C. Author"),
                "Computing");

        addBookToSystem(
                new Book("978004", "The Sea", "D. Author"),
                "Fiction");

        addBookToSystem(
                new Book("978005", "Island Stories", "E. Author"),
                "Fiction");
    }

    private static void runMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Tambah buku");
            System.out.println("2. Papar semua buku");
            System.out.println("3. Cari buku menggunakan BST");
            System.out.println("4. Buang buku");
            System.out.println("5. Tambah permintaan pinjaman");
            System.out.println("6. Papar queue pinjaman");
            System.out.println("7. Proses permintaan seterusnya");
            System.out.println("8. Pulangkan buku");
            System.out.println("9. Bubble Sort buku mengikut ISBN");
            System.out.println("10. Insertion Sort buku mengikut ISBN");
            System.out.println("11. Binary Search buku mengikut ISBN");
            System.out.println("12. Cadangan buku menggunakan BFS");
            System.out.println("13. Papar graph");
            System.out.println("0. Keluar");

            int choice = readInt("Pilih menu: ");

            switch (choice) {
                case 1:
                    addBookMenu();
                    break;
                case 2:
                    inventory.displayAll();
                    break;
                case 3:
                    searchBookMenu();
                    break;
                case 4:
                    removeBookMenu();
                    break;
                case 5:
                    addBorrowRequestMenu();
                    break;
                case 6:
                    borrowQueue.displayQueue();
                    break;
                case 7:
                    processNextBorrowRequest();
                    break;
                case 8:
                    returnBookMenu();
                    break;
                case 9:
                    showBubbleSort();
                    break;
                case 10:
                    showInsertionSort();
                    break;
                case 11:
                    binarySearchMenu();
                    break;
                case 12:
                    recommendationMenu();
                    break;
                case 13:
                    recommendationService.displayGraph();
                    break;
                case 0:
                    running = false;
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak sah. Cuba lagi.");
            }
        }
    }

    private static void addBookMenu() {
        String isbn = readText("ISBN: ");
        String title = readText("Tajuk buku: ");
        String author = readText("Nama penulis: ");
        String category = readText("Kategori buku: ");

        try {
            Book book = new Book(isbn, title, author);

            if (addBookToSystem(book, category)) {
                System.out.println("Buku berjaya ditambah.");
            } else {
                System.out.println("ISBN itu sudah wujud.");
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Ralat: " + exception.getMessage());
        }
    }

    private static boolean addBookToSystem(Book book, String category) {
        if (bookIndex.findByIsbn(book.getIsbn()) != null) {
            return false;
        }

        boolean addedToList = inventory.add(book);
        boolean addedToBst = bookIndex.add(book);

        if (addedToList && addedToBst) {
            recommendationService.addBookCategory(
                    book.getIsbn(),
                    category
            );
            return true;
        }

        return false;
    }

    private static void searchBookMenu() {
        String isbn = readText("Masukkan ISBN untuk dicari: ");
        Book book = bookIndex.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku tidak ditemui.");
        } else {
            System.out.println("Buku ditemui: " + book);
        }
    }

    private static void removeBookMenu() {
        String isbn = readText("Masukkan ISBN buku untuk dibuang: ");
        Book book = bookIndex.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku tidak ditemui.");
            return;
        }

        if (!book.isAvailable()) {
            System.out.println("Buku sedang dipinjam. Pulangkan dahulu.");
            return;
        }

        inventory.removeByIsbn(isbn);
        bookIndex.removeByIsbn(isbn);
        recommendationService.removeBook(isbn);

        System.out.println("Buku berjaya dibuang daripada inventori dan BST.");
        System.out.println(
                "Nota: hubungan buku dalam graph tidak dibuang oleh "
                        + "RecommendationService semasa ini."
        );
    }

    private static void addBorrowRequestMenu() {
        String borrowerName = readText("Nama peminjam: ");
        String isbn = readText("ISBN buku yang diminta: ");

        Book book = bookIndex.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku dengan ISBN itu tiada dalam inventori.");
            return;
        }

        try {
            BorrowRequest request =
                    new BorrowRequest(borrowerName, isbn);

            borrowQueue.enqueue(request);
            System.out.println("Permintaan dimasukkan ke dalam queue.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Ralat: " + exception.getMessage());
        }
    }

    private static void processNextBorrowRequest() {
        BorrowRequest request = borrowQueue.dequeue();

        if (request == null) {
            System.out.println(
                    "Queue kosong. Tiada permintaan untuk diproses."
            );
            return;
        }

        System.out.println("Memproses permintaan: " + request);

        Book book = bookIndex.findByIsbn(request.getIsbn());

        if (book == null) {
            System.out.println(
                    "Permintaan ditolak: buku tiada dalam inventori."
            );
        } else if (!book.isAvailable()) {
            System.out.println(
                    "Permintaan ditolak: buku sedang dipinjam."
            );
        } else {
            book.setAvailable(false);

            // Rekod hubungan peminjam-buku untuk graph cadangan.
            recommendationService.recordBorrow(
                    request.getBorrowerName(),
                    request.getIsbn()
            );

            System.out.println(
                    "Pinjaman diluluskan. Status buku kini Borrowed."
            );
        }
    }

    private static void returnBookMenu() {
        String isbn = readText("Masukkan ISBN buku yang dipulangkan: ");
        Book book = bookIndex.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku tidak ditemui.");
        } else if (book.isAvailable()) {
            System.out.println(
                    "Buku ini tidak direkodkan sebagai dipinjam."
            );
        } else {
            book.setAvailable(true);
            System.out.println(
                    "Buku berjaya dipulangkan. Status kini Available."
            );
        }
    }

    private static void showBubbleSort() {
        Book[] books = inventory.toArray();

        if (books.length == 0) {
            System.out.println("Tiada buku untuk diisih.");
            return;
        }

        BookSortingSearching.bubbleSort(books);

        System.out.println("Bubble Sort — ISBN menaik:");
        BookSortingSearching.displayBooks(books);
    }

    private static void showInsertionSort() {
        Book[] books = inventory.toArray();

        if (books.length == 0) {
            System.out.println("Tiada buku untuk diisih.");
            return;
        }

        BookSortingSearching.insertionSort(books);

        System.out.println("Insertion Sort — ISBN menaik:");
        BookSortingSearching.displayBooks(books);
    }

    private static void binarySearchMenu() {
        String isbn = readText(
                "Masukkan ISBN untuk Binary Search: "
        );

        // Binary Search memerlukan data disusun mengikut ISBN dahulu.
        Book[] sortedBooks = inventory.toArray();
        BookSortingSearching.insertionSort(sortedBooks);

        int resultIndex =
                BookSortingSearching.binarySearchByIsbn(
                        sortedBooks,
                        isbn
                );

        if (resultIndex == -1) {
            System.out.println("Buku tidak ditemui.");
        } else {
            System.out.println(
                    "Buku ditemui: " + sortedBooks[resultIndex]
            );
        }
    }

    private static void recommendationMenu() {
        String userName = readText(
                "Nama pengguna yang pernah meminjam buku: "
        );

        List<String> recommendations =
                recommendationService.recommendFor(userName);

        if (recommendations.isEmpty()) {
            System.out.println(
                    "Tiada cadangan untuk " + userName + " buat masa ini."
            );
        } else {
            System.out.println(
                    "Cadangan untuk " + userName + " (BFS):"
            );
            recommendationService.displayRecommendations(userName);
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println(
                        "Sila masukkan nombor menu yang sah."
                );
            }
        }
    }
}