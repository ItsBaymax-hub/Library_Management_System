public class Main {
    public static void main(String[] args) {
        BookLinkedList inventory = new BookLinkedList();

        inventory.add(new Book("978001", "Data Structures", "A. Author"));
        inventory.add(new Book("978002", "Java Basics", "B. Author"));

        inventory.displayAll();

        Book found = inventory.findByIsbn("978001");
        System.out.println("\nCarian: " + (found == null ? "Tiada" : found));

        inventory.removeByIsbn("978002");
        System.out.println("\nSelepas buang buku:");
        inventory.displayAll();
    }
}