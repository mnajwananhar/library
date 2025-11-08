import java.util.Objects;

/**
 * Representasi entitas Buku yang disimpan di perpustakaan.
 *
 * <p>Kelas ini bersifat immutable (nilai properti tidak berubah setelah dibuat)
 * dan diidentifikasi secara unik oleh ISBN.</p>
 *
 * @since 1.0
 */
public final class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;

    /**
     * Membuat objek {@code Book} baru.
     *
     * @param isbn   nomor ISBN unik (tidak boleh null atau kosong)
     * @param title  judul buku (tidak boleh null atau kosong)
     * @param author nama penulis (tidak boleh null atau kosong)
     * @param year   tahun terbit (contoh: 2024)
     * @throws IllegalArgumentException jika {@code isbn}, {@code title}, atau {@code author} null/kosong
     */
    public Book(String isbn, String title, String author, int year) {
        if (isBlank(isbn)) {
            throw new IllegalArgumentException("ISBN tidak boleh kosong");
        }
        if (isBlank(title)) {
            throw new IllegalArgumentException("Judul tidak boleh kosong");
        }
        if (isBlank(author)) {
            throw new IllegalArgumentException("Penulis tidak boleh kosong");
        }
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.year = year;
    }

    /**
     * Mengembalikan ISBN buku.
     *
     * @return ISBN sebagai {@code String}
     */
    public String getIsbn() {
        return isbn;
    }

    /**
     * Mengembalikan judul buku.
     *
     * @return judul sebagai {@code String}
     */
    public String getTitle() {
        return title;
    }

    /**
     * Mengembalikan nama penulis buku.
     *
     * @return penulis sebagai {@code String}
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Mengembalikan tahun terbit buku.
     *
     * @return tahun terbit sebagai {@code int}
     */
    public int getYear() {
        return year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(isbn);
    }

    @Override
    public String toString() {
        return String.format("%s — '%s' oleh %s (%d)", isbn, title, author, year);
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
