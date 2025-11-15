// Import library yang diperlukan
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * TransaksiDAO - Data Access Object Pattern untuk entity Transaksi
 * Implementasi Single Responsibility Principle (SRP)
 * Menangani semua operasi CRUD untuk data transaksi
 */
public class TransaksiDAO {
    // Object koneksi ke database
    private Connection dbConnection;

    /**
     * Constructor - Inisialisasi koneksi dan setup tabel database
     */
    public TransaksiDAO() {
        this.dbConnection = KoneksiDatabase.getConnection();
        initializeTable();
    }

    /**
     * Method untuk membuat struktur tabel jika belum tersedia
     * Defensive programming approach
     */
    private void initializeTable() {
        String queryCreateTable = "CREATE TABLE IF NOT EXISTS transaksi (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "tanggal DATE," +
                "jumlah DOUBLE," +
                "kategori TEXT," +
                "deskripsi TEXT)";
        
        try (Statement statement = dbConnection.createStatement()) {
            statement.execute(queryCreateTable);
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * Method untuk menambahkan record transaksi baru ke database
     * @param transaksi Object transaksi yang akan ditambahkan
     * @throws SQLException ketika terjadi error pada database
     */
    public void insert(Transaksi transaksi) throws SQLException {
        String insertQuery = "INSERT INTO transaksi (tanggal, jumlah, kategori, deskripsi) VALUES (?, ?, ?, ?)";
        
        try (PreparedStatement preparedStmt = dbConnection.prepareStatement(insertQuery)) {
            preparedStmt.setDate(1, new java.sql.Date(transaksi.getTanggal().getTime()));
            preparedStmt.setDouble(2, transaksi.getJumlah());
            preparedStmt.setString(3, transaksi.getKategori());
            preparedStmt.setString(4, transaksi.getDeskripsi());
            preparedStmt.executeUpdate();
        }
    }

    /**
     * Method untuk memperbarui data transaksi yang sudah ada
     * @param transaksi Object transaksi dengan data terbaru
     */
    public void update(Transaksi transaksi) throws SQLException {
        String updateQuery = "UPDATE transaksi SET tanggal=?, jumlah=?, kategori=?, deskripsi=? WHERE id=?";
        
        try (PreparedStatement preparedStmt = dbConnection.prepareStatement(updateQuery)) {
            preparedStmt.setDate(1, new java.sql.Date(transaksi.getTanggal().getTime()));
            preparedStmt.setDouble(2, transaksi.getJumlah());
            preparedStmt.setString(3, transaksi.getKategori());
            preparedStmt.setString(4, transaksi.getDeskripsi());
            preparedStmt.setInt(5, transaksi.getId());
            preparedStmt.executeUpdate();
        }
    }

    /**
     * Method untuk menghapus record transaksi berdasarkan ID
     * @param id ID transaksi yang akan dihapus
     */
    public void delete(int id) throws SQLException {
        String deleteQuery = "DELETE FROM transaksi WHERE id=?";
        
        try (PreparedStatement preparedStmt = dbConnection.prepareStatement(deleteQuery)) {
            preparedStmt.setInt(1, id);
            preparedStmt.executeUpdate();
        }
    }

    /**
     * Method untuk mengambil seluruh data transaksi dari database
     * @return List berisi semua object Transaksi
     */
    public List<Transaksi> getAll() throws SQLException {
        List<Transaksi> daftarTransaksi = new ArrayList<>();
        String selectAllQuery = "SELECT * FROM transaksi";
        
        try (Statement stmt = dbConnection.createStatement();
             ResultSet resultSet = stmt.executeQuery(selectAllQuery)) {
            
            while (resultSet.next()) {
                Transaksi transaksiObj = new Transaksi();
                transaksiObj.setId(resultSet.getInt("id"));
                transaksiObj.setTanggal(resultSet.getDate("tanggal"));
                transaksiObj.setJumlah(resultSet.getDouble("jumlah"));
                transaksiObj.setKategori(resultSet.getString("kategori"));
                transaksiObj.setDeskripsi(resultSet.getString("deskripsi"));
                daftarTransaksi.add(transaksiObj);
            }
        }
        return daftarTransaksi;
    }

    /**
     * Method pencarian transaksi berdasarkan keyword tertentu
     * @param keyword kata kunci untuk pencarian
     * @return List transaksi yang cocok dengan keyword
     */
    public List<Transaksi> search(String keyword) throws SQLException {
        List<Transaksi> hasilPencarian = new ArrayList<>();
        String searchQuery = "SELECT * FROM transaksi WHERE LOWER(deskripsi) LIKE LOWER(?) OR LOWER(kategori) LIKE LOWER(?)";
        
        try (PreparedStatement preparedStmt = dbConnection.prepareStatement(searchQuery)) {
            String keywordPattern = "%" + keyword + "%";
            preparedStmt.setString(1, keywordPattern);
            preparedStmt.setString(2, keywordPattern);
            
            try (ResultSet resultSet = preparedStmt.executeQuery()) {
                while (resultSet.next()) {
                    Transaksi transaksiObj = new Transaksi();
                    transaksiObj.setId(resultSet.getInt("id"));
                    transaksiObj.setTanggal(resultSet.getDate("tanggal"));
                    transaksiObj.setJumlah(resultSet.getDouble("jumlah"));
                    transaksiObj.setKategori(resultSet.getString("kategori"));
                    transaksiObj.setDeskripsi(resultSet.getString("deskripsi"));
                    hasilPencarian.add(transaksiObj);
                }
            }
        }
        return hasilPencarian;
    }

    /**
     * Method untuk mengambil transaksi berdasarkan index baris tertentu
     * @param rowIndex index baris yang akan diambil
     * @return Object Transaksi atau null jika tidak ditemukan
     */
    public Transaksi getByRowIndex(int rowIndex) throws SQLException {
        String queryWithOffset = "SELECT * FROM transaksi LIMIT 1 OFFSET ?";
        
        try (PreparedStatement preparedStmt = dbConnection.prepareStatement(queryWithOffset)) {
            preparedStmt.setInt(1, rowIndex);
            
            try (ResultSet resultSet = preparedStmt.executeQuery()) {
                if (resultSet.next()) {
                    Transaksi transaksiObj = new Transaksi();
                    transaksiObj.setId(resultSet.getInt("id"));
                    transaksiObj.setTanggal(resultSet.getDate("tanggal"));
                    transaksiObj.setJumlah(resultSet.getDouble("jumlah"));
                    transaksiObj.setKategori(resultSet.getString("kategori"));
                    transaksiObj.setDeskripsi(resultSet.getString("deskripsi"));
                    return transaksiObj;
                }
            }
        }
        return null;
    }
}