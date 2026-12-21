public class BorrowRequest {
    private final String borrowerName;
    private final String isbn;

    public BorrowRequest(String borrowerName, String isbn) {
        if (borrowerName == null || borrowerName.isBlank()
                || isbn == null || isbn.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama peminjam dan ISBN tidak boleh kosong.");
        }

        this.borrowerName = borrowerName.trim();
        this.isbn = isbn.trim();
    }

    public String getBorrowerName() {
        return borrowerName;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String toString() {
        return borrowerName + " meminta buku ISBN " + isbn;
    }
}