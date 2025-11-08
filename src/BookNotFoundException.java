/**
 * Pengecualian yang menandakan bahwa buku yang diminta tidak ditemukan
 * di dalam koleksi perpustakaan.
 *
 * <p>Pengecualian ini bertipe checked exception sehingga pemanggil metode
 * yang dapat memicu kondisi ini harus menangani atau mendeklarasikannya
 * menggunakan {@code throws}.</p>
 *
 * @since 1.0
 */
public class BookNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Membuat pengecualian dengan pesan tertentu.
     *
     * @param message pesan yang menjelaskan penyebab pengecualian
     */
    public BookNotFoundException(String message) {
        super(message);
    }

    /**
     * Membuat pengecualian dengan pesan dan penyebab asli (cause).
     *
     * @param message pesan yang menjelaskan penyebab pengecualian
     * @param cause   penyebab asli (dapat bernilai {@code null})
     */
    public BookNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
