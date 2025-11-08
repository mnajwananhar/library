import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Perpustakaan sederhana yang menyimpan koleksi buku dan menyediakan
 * operasi dasar seperti tambah, cari, hapus, dan daftar.
 *
 * <p>Kelas ini aman digunakan di thread tunggal. Untuk penggunaan multi-thread,
 * bungkus dengan sinkronisasi eksternal atau gunakan koleksi thread-safe.</p>
 *
 * @since 1.0
 */
public class Library {

    private final Map<String, Book> booksByIsbn = new LinkedHashMap<>();

    /**
     * Membuat instance perpustakaan kosong.
     * Koleksi awal tidak berisi buku apa pun.
     */
    public Library() {
    }

    /**
     * Menambahkan buku ke dalam koleksi.
     *
     * @param book objek buku yang akan ditambahkan (tidak boleh {@code null})
     * @throws IllegalArgumentException jika {@code book} bernilai {@code null}
     *                                  atau ISBN sudah ada di koleksi
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Buku tidak boleh null");
        }
        String isbn = book.getIsbn();
        if (booksByIsbn.containsKey(isbn)) {
            throw new IllegalArgumentException("Buku dengan ISBN " + isbn + " sudah ada");
        }
        booksByIsbn.put(isbn, book);
    }

    /**
     * Mengambil buku berdasarkan ISBN.
     *
     * @param isbn ISBN buku yang dicari (tidak boleh null/kosong)
     * @return buku yang sesuai
     * @throws IllegalArgumentException   jika ISBN null atau kosong
     * @throws BookNotFoundException jika buku dengan ISBN diberikan tidak ditemukan
     */
    public Book getBookByIsbn(String isbn) throws BookNotFoundException {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN tidak boleh kosong");
        }
        Book book = booksByIsbn.get(isbn);
        if (book == null) {
            throw new BookNotFoundException("Buku dengan ISBN " + isbn + " tidak ditemukan");
        }
        return book;
    }

    /**
     * Menghapus buku berdasarkan ISBN.
     *
     * @param isbn ISBN buku yang akan dihapus (tidak boleh null/kosong)
     * @return {@code true} jika buku ditemukan dan dihapus; {@code false} jika tidak ada
     * @throws IllegalArgumentException jika ISBN null atau kosong
     */
    public boolean removeByIsbn(String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("ISBN tidak boleh kosong");
        }
        return booksByIsbn.remove(isbn) != null;
    }

    /**
     * Mengembalikan daftar semua buku dalam urutan penambahan.
     *
     * @return daftar tidak dapat dimodifikasi yang berisi semua buku
     */
    public List<Book> listBooks() {
        return Collections.unmodifiableList(new ArrayList<>(booksByIsbn.values()));
    }

    /**
     * Mencari buku berdasarkan judul. Pencarian tidak peka huruf besar/kecil (case-insensitive)
     * dan cocok jika judul mengandung kata kunci.
     *
     * @param keyword kata kunci untuk dicari pada judul (jika {@code null} dianggap kosong)
     * @return daftar tidak dapat dimodifikasi berisi buku yang cocok; mungkin kosong
     */
    public List<Book> searchByTitle(String keyword) {
        String q = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT);
        List<Book> result = new ArrayList<>();
        for (Book b : booksByIsbn.values()) {
            if (b.getTitle().toLowerCase(Locale.ROOT).contains(q)) {
                result.add(b);
            }
        }
        return Collections.unmodifiableList(result);
    }
}
