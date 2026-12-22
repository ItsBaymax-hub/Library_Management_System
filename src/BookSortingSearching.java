public class BookSortingSearching {

    // Bubble Sort: susun ISBN menaik.
    public static void bubbleSort(Book[] books) {
        for (int i = 0; i < books.length - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < books.length - 1 - i; j++) {
                if (books[j].getIsbn()
                        .compareTo(books[j + 1].getIsbn()) > 0) {

                    Book temporary = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temporary;
                    swapped = true;
                }
            }

            // Jika tiada pertukaran, array sudah tersusun.
            if (!swapped) {
                break;
            }
        }
    }

    // Insertion Sort: susun ISBN menaik.
    public static void insertionSort(Book[] books) {
        for (int i = 1; i < books.length; i++) {
            Book currentBook = books[i];
            int j = i - 1;

            while (j >= 0
                    && books[j].getIsbn()
                            .compareTo(currentBook.getIsbn()) > 0) {
                books[j + 1] = books[j];
                j--;
            }

            books[j + 1] = currentBook;
        }
    }

    // Binary Search; input mesti sudah disusun mengikut ISBN menaik.
    // Pulangkan index buku jika dijumpai; pulangkan -1 jika tiada.
    public static int binarySearchByIsbn(Book[] sortedBooks, String isbn) {
        if (sortedBooks == null || isbn == null) {
            return -1;
        }

        int low = 0;
        int high = sortedBooks.length - 1;
        String searchKey = isbn.trim();

        while (low <= high) {
            int middle = low + (high - low) / 2;

            int comparison = sortedBooks[middle].getIsbn()
                    .compareTo(searchKey);

            if (comparison == 0) {
                return middle;
            } else if (comparison < 0) {
                low = middle + 1;
            } else {
                high = middle - 1;
            }
        }

        return -1;
    }

    public static void displayBooks(Book[] books) {
        for (Book book : books) {
            System.out.println(book);
        }
    }
}