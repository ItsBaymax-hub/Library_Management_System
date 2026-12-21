import java.util.Scanner;

public class Main {
    private static final Scanner INPUT = new Scanner(System.in);

    private static final BookLinkedList inventory = new BookLinkedList();
    private static final BookBST bookIndex = new BookBST();
    private static final BorrowQueue borrowQueue = new BorrowQueue();

    public static void main(String[] args) {
        addSampleBooks();
        runMenu();
    }

    private static void addSampleBooks() {
        addBookToSystem(
                new Book("978001", "Data Structures", "A. Author"));
        addBookToSystem(
                new Book("978002", "Java Basics", "B. Author"));
        addBookToSystem(
                new Book("978003", "Algorithms", "C. Author"));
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

        try {
            Book book = new Book(isbn, title, author);

            if (addBookToSystem(book)) {
                System.out.println("Buku berjaya ditambah.");
            } else {
                System.out.println("ISBN itu sudah wujud.");
            }
        } catch (IllegalArgumentException exception) {
            System.out.println("Ralat: " + exception.getMessage());
        }
    }

    private static boolean addBookToSystem(Book book) {
        if (bookIndex.findByIsbn(book.getIsbn()) != null) {
            return false;
        }

        boolean addedToList = inventory.add(book);
        boolean addedToBst = bookIndex.add(book);

        return addedToList && addedToBst;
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
        System.out.println("Buku berjaya dibuang daripada inventori dan BST.");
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
            BorrowRequest request = new BorrowRequest(borrowerName, isbn);
            borrowQueue.enqueue(request);
            System.out.println("Permintaan dimasukkan ke dalam queue.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Ralat: " + exception.getMessage());
        }
    }

    private static void processNextBorrowRequest() {
        BorrowRequest request = borrowQueue.dequeue();

        if (request == null) {
            System.out.println("Queue kosong. Tiada permintaan untuk diproses.");
            return;
        }

        System.out.println("Memproses permintaan: " + request);

        Book book = bookIndex.findByIsbn(request.getIsbn());

        if (book == null) {
            System.out.println("Permintaan ditolak: buku tiada dalam inventori.");
        } else if (!book.isAvailable()) {
            System.out.println("Permintaan ditolak: buku sedang dipinjam.");
        } else {
            book.setAvailable(false);
            System.out.println("Pinjaman diluluskan. Status buku kini Borrowed.");
        }
    }

    private static void returnBookMenu() {
        String isbn = readText("Masukkan ISBN buku yang dipulangkan: ");
        Book book = bookIndex.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku tidak ditemui.");
        } else if (book.isAvailable()) {
            System.out.println("Buku ini tidak direkodkan sebagai dipinjam.");
        } else {
            book.setAvailable(true);
            System.out.println("Buku berjaya dipulangkan. Status kini Available.");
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
                System.out.println("Sila masukkan nombor menu yang sah.");
            }
        }
    }
}