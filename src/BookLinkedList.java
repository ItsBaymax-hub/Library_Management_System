public class BookLinkedList {
    private static class Node {
        private final Book book;
        private Node next;

        private Node(Book book) {
            this.book = book;
        }
    }

    private Node head;

    public boolean add(Book book) {
        if (book == null || findByIsbn(book.getIsbn()) != null) {
            return false;
        }

        Node newNode = new Node(book);

        if (head == null) {
            head = newNode;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        return true;
    }

    public Book findByIsbn(String isbn) {
        if (isbn == null) {
            return null;
        }

        Node current = head;
        while (current != null) {
            if (current.book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                return current.book;
            }
            current = current.next;
        }

        return null;
    }

    public boolean removeByIsbn(String isbn) {
        if (isbn == null || head == null) {
            return false;
        }

        if (head.book.getIsbn().equalsIgnoreCase(isbn.trim())) {
            head = head.next;
            return true;
        }

        Node current = head;
        while (current.next != null) {
            if (current.next.book.getIsbn().equalsIgnoreCase(isbn.trim())) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Belum ada buku dalam inventori.");
            return;
        }

        System.out.println("ISBN | Title | Author | Status");
        Node current = head;
        while (current != null) {
            System.out.println(current.book);
            current = current.next;
        }
    }
}