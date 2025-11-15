import java.util.Date;
import com.google.gson.annotations.SerializedName;

/**
 * Transaksi - Model class untuk merepresentasikan entitas transaksi keuangan
 * Mengimplementasikan prinsip Encapsulation (OOP)
 * Semua field bersifat private dengan akses melalui getter/setter
 */
public class Transaksi {
    // Atribut-atribut private untuk encapsulation
    @SerializedName("id")
    private int transaksiId;          // Identifier unik transaksi
    
    @SerializedName("tanggal")
    private Date tanggalTransaksi;    // Waktu terjadinya transaksi
    
    @SerializedName("jumlah") 
    private double nominalTransaksi;  // Nominal uang dalam transaksi
    
    @SerializedName("kategori")
    private String jenisTransaksi;    // Jenis: Pendapatan atau Pengeluaran
    
    @SerializedName("deskripsi")
    private String keteranganDetail;  // Detail keterangan transaksi

    // Constructor default tanpa parameter
    public Transaksi() {
        // Default constructor
    }

    // Constructor dengan parameter lengkap
    public Transaksi(Date tanggal, double jumlah, String kategori, String deskripsi) {
        this.tanggalTransaksi = tanggal;
        this.nominalTransaksi = jumlah;
        this.jenisTransaksi = kategori;
        this.keteranganDetail = deskripsi;
    }

    // Accessor methods (Getter & Setter) dengan validasi
    /**
     * Getter untuk ID transaksi
     * @return nilai ID transaksi
     */
    public int getId() {
        return transaksiId;
    }

    /**
     * Setter untuk ID transaksi dengan validasi
     * @param id nilai ID yang akan di-set
     * @throws IllegalArgumentException jika ID negatif
     */
    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID harus bernilai positif");
        }
        this.transaksiId = id;
    }

    /**
     * Getter untuk tanggal transaksi
     */
    public Date getTanggal() {
        return tanggalTransaksi;
    }

    /**
     * Setter untuk tanggal transaksi
     */
    public void setTanggal(Date tanggal) {
        this.tanggalTransaksi = tanggal;
    }

    /**
     * Getter untuk jumlah nominal transaksi
     */
    public double getJumlah() {
        return nominalTransaksi;
    }

    /**
     * Setter untuk jumlah nominal transaksi
     */
    public void setJumlah(double jumlah) {
        this.nominalTransaksi = jumlah;
    }

    /**
     * Getter untuk kategori/jenis transaksi
     */
    public String getKategori() {
        return jenisTransaksi;
    }

    /**
     * Setter untuk kategori/jenis transaksi
     */
    public void setKategori(String kategori) {
        this.jenisTransaksi = kategori;
    }

    /**
     * Getter untuk deskripsi transaksi
     */
    public String getDeskripsi() {
        return keteranganDetail;
    }

    /**
     * Setter untuk deskripsi transaksi
     */
    public void setDeskripsi(String deskripsi) {
        this.keteranganDetail = deskripsi;
    }
}