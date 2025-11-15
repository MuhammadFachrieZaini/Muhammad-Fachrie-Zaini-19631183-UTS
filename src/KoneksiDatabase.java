import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * KoneksiDatabase - Kelas untuk manajemen koneksi ke database SQLite
 * Menggunakan pattern Singleton untuk memastikan hanya satu instance koneksi
 * Design Pattern: Singleton
 */
public class KoneksiDatabase {
    // Instance tunggal untuk koneksi database
    private static Connection dbConnection;
    private static final String DATABASE_PATH = "jdbc:sqlite:database/keuangan.db";
    
    // Private constructor mencegah instansiasi dari luar kelas
    private KoneksiDatabase() {
        // Singleton pattern implementation
    }
    
    /**
     * Method untuk mendapatkan koneksi database
     * Membuat koneksi baru jika belum ada atau sudah tertutup
     * @return Connection object, null jika terjadi error
     */
    public static Connection getConnection() {
        try {
            // Cek apakah koneksi sudah ada dan masih aktif
            if (dbConnection == null || dbConnection.isClosed()) {
                // Load SQLite JDBC driver
                Class.forName("org.sqlite.JDBC");
                
                // Buat koneksi baru ke database
                dbConnection = DriverManager.getConnection(DATABASE_PATH);
                System.out.println("Koneksi database berhasil dibuat");
            }
            return dbConnection;
        } catch (ClassNotFoundException ex) {
            System.err.println("Driver SQLite JDBC tidak ditemukan: " + ex.getMessage());
            return null;
        } catch (SQLException ex) {
            System.err.println("Gagal membuat koneksi database: " + ex.getMessage());
            return null;
        }
    }
    
    /**
     * Method untuk menutup koneksi database secara aman
     * Membebaskan resource yang digunakan oleh koneksi
     */
    public static void closeConnection() {
        try {
            if (dbConnection != null && !dbConnection.isClosed()) {
                dbConnection.close();
                System.out.println("Koneksi database telah ditutup");
            }
        } catch (SQLException ex) {
            System.err.println("Error saat menutup koneksi: " + ex.getMessage());
        }
    }
}