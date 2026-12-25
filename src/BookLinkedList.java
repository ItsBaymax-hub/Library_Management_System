public class BookLinkedList {
    private static class Node {
        private Book book;
        private Node next;

        private Node(Book book) {
            this.book = book;
            this.next = null;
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

        String key = isbn.trim();

        if (head.book.getIsbn().equalsIgnoreCase(key)) {
            head = head.next;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.book.getIsbn().equalsIgnoreCase(key)) {
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }

        return false;
    }

    public void displayAll() {
        if (head == null) {
            System.out.println("Inventori kosong.");
            return;
        }

        System.out.println("ISBN | Title | Author | Status");

        Node current = head;
        while (current != null) {
            System.out.println(current.book);
            current = current.next;
        }
    }

    public Book[] toArray() {
        int count = 0;
        Node current = head;

        while (current != null) {
            count++;
            current = current.next;
        }

        Book[] books = new Book[count];
        current = head;

        for (int i = 0; i < count; i++) {
            books[i] = current.book;
            current = current.next;
        }

        return books;
    }
}