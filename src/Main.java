public class Main {
    public static void main(String[] args) {
        BookLinkedList inventory = new BookLinkedList();
        BookBST bst = new BookBST();

        Book book1 = new Book(
                "978001",
                "Data Structures",
                "A. Author"
        );

        Book book2 = new Book(
                "978002",
                "Java Basics",
                "B. Author"
        );

        Book book3 = new Book(
                "978003",
                "Algorithms",
                "C. Author"
        );

        // Tambah setiap buku ke kedua-dua struktur
        addBookToSystem(inventory, bst, book1);
        addBookToSystem(inventory, bst, book2);
        addBookToSystem(inventory, bst, book3);

        System.out.println("=== Semua buku dalam Linked List ===");
        inventory.displayAll();

        System.out.println("\n=== Buku dalam BST (susunan ISBN) ===");
        bst.displayInOrder();

        System.out.println("\n=== Carian menggunakan BST ===");
        String searchIsbn = "978002";
        Book found = bst.findByIsbn(searchIsbn);

        if (found == null) {
            System.out.println("Buku tidak ditemui.");
        } else {
            System.out.println("Buku ditemui: " + found);
        }

        System.out.println("\n=== Buang buku 978002 ===");
        removeBookFromSystem(inventory, bst, "978002");

        System.out.println("\n=== Linked List selepas buang ===");
        inventory.displayAll();

        System.out.println("\n=== BST selepas buang ===");
        bst.displayInOrder();
    }

    private static void addBookToSystem(
            BookLinkedList inventory,
            BookBST bst,
            Book book) {

        // Semak dahulu supaya kedua-dua struktur kekal selari
        if (inventory.findByIsbn(book.getIsbn()) != null) {
            System.out.println("ISBN sudah wujud: " + book.getIsbn());
            return;
        }

        inventory.add(book);
        bst.add(book);
    }

    private static void removeBookFromSystem(
            BookLinkedList inventory,
            BookBST bst,
            String isbn) {

        Book book = inventory.findByIsbn(isbn);

        if (book == null) {
            System.out.println("Buku tidak ditemui: " + isbn);
            return;
        }

        inventory.removeByIsbn(isbn);
        bst.removeByIsbn(isbn);
        System.out.println("Buku berjaya dibuang: " + isbn);
    }
}