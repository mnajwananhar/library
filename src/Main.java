/**
 * Titik masuk (entry point) aplikasi contoh Perpustakaan sederhana.
 *
 * <p>Aplikasi ini mendemonstrasikan cara:
 * <ul>
 *   <li>Menambah buku ke dalam perpustakaan</li>
 *   <li>Menampilkan daftar buku</li>
 *   <li>Mencari buku berdasarkan judul</li>
 *   <li>Menangani pengecualian ketika buku tidak ditemukan</li>
 * </ul>
 *
 * <p>Contoh penggunaan singkat:
 * <pre>{@code
 * Library lib = new Library();
 * lib.addBook(new Book("978-602-03-2478-2", "Pemrograman Java", "A. Programmer", 2024));
 * System.out.println(lib.getBookByIsbn("978-602-03-2478-2"));
 * }</pre>
 *
 * @since 1.0
 */
public class Main {

    /**
     * Kelas utilitas yang tidak dimaksudkan untuk diinstansiasi.
     * Gunakan metode {@link #main(String[])} sebagai titik masuk aplikasi.
     */
    private Main() {
    }

    /**
     * Metode utama untuk menjalankan aplikasi contoh.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("978-602-03-2478-2", "Pemrograman Java", "Adi Programmer", 2024));
        library.addBook(new Book("978-602-03-1234-5", "Algoritma dan Struktur Data", "Budi Santoso", 2023));
        library.addBook(new Book("978-602-03-6789-0", "Pengantar Basis Data", "Citra Dewi", 2022));

        System.out.println("Daftar semua buku:");
        for (Book b : library.listBooks()) {
            System.out.println(" - " + b);
        }

        System.out.println("\nHasil pencarian judul mengandung 'data':");
        for (Book b : library.searchByTitle("data")) {
            System.out.println(" - " + b);
        }

        try {
            Book found = library.getBookByIsbn("978-602-03-2478-2");
            System.out.println("\nDitemukan: " + found);

            library.getBookByIsbn("000-000-0000");
        } catch (BookNotFoundException e) {
            System.out.println("\nTerjadi kesalahan: " + e.getMessage());
        }
    }
}
