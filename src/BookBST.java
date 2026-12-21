public class BookBST {
    private static class Node {
        private Book book;
        private Node left;
        private Node right;

        private Node(Book book) {
            this.book = book;
            this.left = null;
            this.right = null;
        }
    }

    private Node root;

    public boolean add(Book book) {
        if (book == null || findByIsbn(book.getIsbn()) != null) {
            return false;
        }

        root = insert(root, book);
        return true;
    }

    private Node insert(Node current, Book book) {
        if (current == null) {
            return new Node(book);
        }

        int comparison = book.getIsbn()
                .compareToIgnoreCase(current.book.getIsbn());

        if (comparison < 0) {
            current.left = insert(current.left, book);
        } else if (comparison > 0) {
            current.right = insert(current.right, book);
        }

        return current;
    }

    public Book findByIsbn(String isbn) {
        if (isbn == null) {
            return null;
        }

        String key = isbn.trim();
        Node current = root;

        while (current != null) {
            int comparison = key.compareToIgnoreCase(
                    current.book.getIsbn());

            if (comparison == 0) {
                return current.book;
            } else if (comparison < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }

        return null;
    }

    public boolean removeByIsbn(String isbn) {
        if (isbn == null || findByIsbn(isbn) == null) {
            return false;
        }

        root = delete(root, isbn.trim());
        return true;
    }

    private Node delete(Node current, String isbn) {
        if (current == null) {
            return null;
        }

        int comparison = isbn.compareToIgnoreCase(
                current.book.getIsbn());

        if (comparison < 0) {
            current.left = delete(current.left, isbn);
        } else if (comparison > 0) {
            current.right = delete(current.right, isbn);
        } else {
            // Tiada anak kiri
            if (current.left == null) {
                return current.right;
            }

            // Tiada anak kanan
            if (current.right == null) {
                return current.left;
            }

            // Ada dua anak: ambil nilai terkecil di subtree kanan
            Node successor = findMinimum(current.right);
            current.book = successor.book;
            current.right = delete(
                    current.right,
                    successor.book.getIsbn());
        }

        return current;
    }

    private Node findMinimum(Node current) {
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public void displayInOrder() {
        if (root == null) {
            System.out.println("BST kosong.");
            return;
        }

        System.out.println("ISBN | Title | Author | Status");
        displayInOrder(root);
    }

    private void displayInOrder(Node current) {
        if (current == null) {
            return;
        }

        displayInOrder(current.left);
        System.out.println(current.book);
        displayInOrder(current.right);
    }
}