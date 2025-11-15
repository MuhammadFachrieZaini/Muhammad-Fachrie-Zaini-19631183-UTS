/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

// Import library yang diperlukan
import java.sql.SQLException;
import java.util.List;
import java.text.NumberFormat;
import java.util.Locale;
// import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.JFileChooser;
import javax.swing.table.DefaultTableModel;
// Add these imports
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

/**
 * AplikasiKeuanganPribadi - Main GUI class untuk aplikasi manajemen keuangan
 * Extends JFrame untuk membuat window aplikasi
 * 
 * @author Riska
 */
public class AplikasiKeuanganPribadi extends javax.swing.JFrame {
    // DAO object untuk operasi database
    private TransaksiDAO dataAccessObject;
    // Object transaksi yang sedang aktif/dipilih
    private Transaksi transaksiTerpilih;
    // Formatter untuk format mata uang Indonesia (Rupiah)
    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
    // Gson object untuk JSON serialization/deserialization
    private final Gson gsonParser = new GsonBuilder()
        .setDateFormat("yyyy-MM-dd")
        .setPrettyPrinting()
        .create();

    /**
     * Constructor - Inisialisasi komponen GUI dan load data awal
     */
    public AplikasiKeuanganPribadi() {
        initComponents();
        dataAccessObject = new TransaksiDAO();
        loadData();
    }

    /**
     * Method untuk memuat/refresh data ke dalam tabel
     */
    private void loadData() {
        try {
            List<Transaksi> semuaTransaksi = dataAccessObject.getAll();
            DefaultTableModel tableModel = (DefaultTableModel) jTable1.getModel();
            tableModel.setRowCount(0);

            for (Transaksi itemTransaksi : semuaTransaksi) {
                tableModel.addRow(new Object[] {
                        itemTransaksi.getTanggal(),
                        formatRupiah(itemTransaksi.getJumlah()),
                        itemTransaksi.getKategori(),
                        itemTransaksi.getDeskripsi()
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    /**
     * Method untuk memformat nilai numerik ke format mata uang Rupiah
     */
    private String formatRupiah(double amount) {
        return formatRupiah.format(amount);
    }

    /**
     * Method untuk parsing string Rupiah menjadi nilai double
     */
    private double parseRupiah(String amount) {
        try {
            // Bersihkan simbol mata uang dan karakter pemisah
            String cleanedValue = amount.replace("Rp", "")
                    .replace(".", "")
                    .replace(",", ".")
                    .trim();
            return Double.parseDouble(cleanedValue);
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }

    /**
     * Method untuk validasi input form sebelum proses data
     */
    private boolean validateInput() {
        // Validasi field tanggal
        if (jDateChooser1.getDate() == null) {
            JOptionPane.showMessageDialog(this,
                    "Field tanggal wajib diisi!",
                    "Error Validasi",
                    JOptionPane.WARNING_MESSAGE);
            jDateChooser1.requestFocus();
            return false;
        }

        // Validasi field nominal
        String inputJumlah = txtJumlah.getText().trim();
        if (inputJumlah.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Field jumlah tidak boleh kosong!",
                    "Error Validasi",
                    JOptionPane.WARNING_MESSAGE);
            txtJumlah.requestFocus();
            return false;
        }

        try {
            double nilaiJumlah = parseRupiah(inputJumlah);
            if (nilaiJumlah <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Nominal harus lebih dari Rp 0!",
                        "Error Validasi",
                        JOptionPane.WARNING_MESSAGE);
                txtJumlah.requestFocus();
                return false;
            }
            if (nilaiJumlah > 999999999999.99) {
                JOptionPane.showMessageDialog(this,
                        "Nominal terlalu besar!\nBatas maksimal: Rp 999.999.999.999,99",
                        "Error Validasi",
                        JOptionPane.WARNING_MESSAGE);
                txtJumlah.requestFocus();
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Format nominal tidak valid!\nContoh format: Rp 10.000 atau 10000",
                    "Error Validasi",
                    JOptionPane.WARNING_MESSAGE);
            txtJumlah.requestFocus();
            return false;
        }

        // Validasi field deskripsi
        String inputDeskripsi = jTextArea1.getText().trim();
        if (inputDeskripsi.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Field deskripsi wajib diisi!",
                    "Error Validasi",
                    JOptionPane.WARNING_MESSAGE);
            jTextArea1.requestFocus();
            return false;
        }
        if (inputDeskripsi.length() > 255) {
            JOptionPane.showMessageDialog(this,
                    "Deskripsi melebihi batas karakter!\nMaksimum 255 karakter.",
                    "Error Validasi",
                    JOptionPane.WARNING_MESSAGE);
            jTextArea1.requestFocus();
            return false;
        }

        return true;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        cbKategori = new javax.swing.JComboBox<>();
        btnTambah = new javax.swing.JButton();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnMuat = new javax.swing.JButton();
        btnSimpan = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Aplikasi Keuangan Pribadi", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 3, 14))); // NOI18N
        jPanel2.setLayout(new java.awt.GridBagLayout());

        jLabel2.setText("Tanggal");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jLabel2, gridBagConstraints);

        jLabel3.setText("Jumlah");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jLabel3, gridBagConstraints);

        jLabel4.setText("Kategori");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jLabel4, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(txtJumlah, gridBagConstraints);

        cbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pendapatan", "Pengeluaran" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(cbKategori, gridBagConstraints);

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(btnTambah, gridBagConstraints);

        btnUbah.setText("Ubah");
        btnUbah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUbahActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.VERTICAL;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(btnUbah, gridBagConstraints);

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 4;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.VERTICAL;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(btnHapus, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jDateChooser1, gridBagConstraints);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jScrollPane2, gridBagConstraints);

        jLabel1.setText("Deskripsi");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        jPanel2.add(jLabel1, gridBagConstraints);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel3.setLayout(new java.awt.GridBagLayout());

        jLabel5.setText("Cari Data ");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LAST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(4, 15, 0, 4);
        jPanel3.add(jLabel5, gridBagConstraints);

        jTextField3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField3ActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 300;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LAST_LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(10, 11, 0, 15);
        jPanel3.add(jTextField3, gridBagConstraints);

        btnCari.setText("Search");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(10, 14, 0, 9);
        jPanel3.add(btnCari, gridBagConstraints);

        btnMuat.setText("Muat");
        btnMuat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMuatActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 15, 10, 15);
        jPanel3.add(btnMuat, gridBagConstraints);

        btnSimpan.setText("Simpan");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 15, 10, 15);
        jPanel3.add(btnSimpan, gridBagConstraints);

        jScrollPane1.setPreferredSize(new java.awt.Dimension(200, 300));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Tanggal", "Jumlah", "Kategori", "Deskripsi"
            }
        ));
        jTable1.setRowSelectionAllowed(false);
        jTable1.setShowGrid(true);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.gridheight = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.ipadx = 400;
        gridBagConstraints.ipady = 170;
        gridBagConstraints.insets = new java.awt.Insets(10, 10, 10, 10);
        jPanel3.add(jScrollPane1, gridBagConstraints);

        jButton1.setText("Keluar");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.FIRST_LINE_END;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 10);
        jPanel3.add(jButton1, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 516, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, 334, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnTambahActionPerformed
        // Handler untuk tombol Tambah
        if (!validateInput()) {
            return;
        }

        try {
            Transaksi transaksiBaru = new Transaksi(
                    jDateChooser1.getDate(),
                    parseRupiah(txtJumlah.getText().trim()),
                    cbKategori.getSelectedItem().toString(),
                    jTextArea1.getText().trim());
            dataAccessObject.insert(transaksiBaru);
            loadData();
            clearForm();
            JOptionPane.showMessageDialog(this,
                    "Transaksi berhasil ditambahkan!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menambahkan data: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnTambahActionPerformed

    private void btnUbahActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnUbahActionPerformed
        // Handler untuk tombol Ubah
        if (transaksiTerpilih == null) {
            JOptionPane.showMessageDialog(this,
                    "Silakan pilih data yang ingin diubah!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!validateInput()) {
            return;
        }

        try {
            transaksiTerpilih.setTanggal(jDateChooser1.getDate());
            transaksiTerpilih.setJumlah(parseRupiah(txtJumlah.getText().trim()));
            transaksiTerpilih.setKategori(cbKategori.getSelectedItem().toString());
            transaksiTerpilih.setDeskripsi(jTextArea1.getText().trim());

            dataAccessObject.update(transaksiTerpilih);
            loadData();
            clearForm();
            JOptionPane.showMessageDialog(this,
                    "Transaksi berhasil diperbarui!",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal memperbarui data: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }// GEN-LAST:event_btnUbahActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            if (transaksiTerpilih == null) {
                JOptionPane.showMessageDialog(this,
                        "Pilih data yang ingin dihapus terlebih dahulu!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }

            int konfirmasi = JOptionPane.showConfirmDialog(this,
                    "Apakah Anda yakin ingin menghapus transaksi ini?\n" +
                            "Tanggal: " + transaksiTerpilih.getTanggal() + "\n" +
                            "Jumlah: " + transaksiTerpilih.getJumlah() + "\n" +
                            "Kategori: " + transaksiTerpilih.getKategori() + "\n" +
                            "Deskripsi: " + transaksiTerpilih.getDeskripsi(),
                    "Konfirmasi Penghapusan",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (konfirmasi == JOptionPane.YES_OPTION) {
                dataAccessObject.delete(transaksiTerpilih.getId());
                loadData();
                clearForm();
                JOptionPane.showMessageDialog(this,
                        "Transaksi berhasil dihapus!",
                        "Informasi",
                        JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal menghapus data: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            String kataKunci = jTextField3.getText().trim();
            if (kataKunci.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Panduan Pencarian:\n" +
                                "- Ketik kata kunci deskripsi (contoh: 'gaji')\n" +
                                "- Atau cari berdasarkan kategori: 'Pendapatan' / 'Pengeluaran'\n" +
                                "- Pencarian case-insensitive\n" +
                                "- Masukkan minimal 1 karakter",
                        "Info Pencarian",
                        JOptionPane.INFORMATION_MESSAGE);
                return;
            }

            List<Transaksi> hasilCari = dataAccessObject.search(kataKunci);
            DefaultTableModel tableModel = (DefaultTableModel) jTable1.getModel();
            tableModel.setRowCount(0);

            if (hasilCari.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Tidak ada data yang cocok dengan: " + kataKunci + "\n" +
                                "Menampilkan seluruh data.",
                        "Hasil Pencarian",
                        JOptionPane.INFORMATION_MESSAGE);
                loadData();
                jTextField3.setText("");
                return;
            }

            // Tampilkan hasil pencarian
            for (Transaksi item : hasilCari) {
                tableModel.addRow(new Object[] {
                        item.getTanggal(),
                        item.getJumlah(),
                        item.getKategori(),
                        item.getDeskripsi()
                });
            }

            JOptionPane.showMessageDialog(this,
                    "Ditemukan " + hasilCari.size() + " transaksi",
                    "Hasil Pencarian",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Gagal melakukan pencarian: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            loadData();
            jTextField3.setText("");
        }
    }

    private void btnMuatActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnMuatActionPerformed
        importFromJson();
    }// GEN-LAST:event_btnMuatActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_btnSimpanActionPerformed
        exportToJson();
    }// GEN-LAST:event_btnSimpanActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {// GEN-FIRST:event_jTable1MouseClicked
        try {
            int indexBaris = jTable1.getSelectedRow();
            if (indexBaris >= 0) {
                // Ambil object transaksi lengkap termasuk ID
                transaksiTerpilih = dataAccessObject.getByRowIndex(indexBaris);
                if (transaksiTerpilih != null) {
                    // Isi form dengan data terpilih
                    jDateChooser1.setDate(transaksiTerpilih.getTanggal());
                    txtJumlah.setText(formatRupiah(transaksiTerpilih.getJumlah()));
                    cbKategori.setSelectedItem(transaksiTerpilih.getKategori());
                    jTextArea1.setText(transaksiTerpilih.getDeskripsi());
                }
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengambil data: " + ex.getMessage());
        }
    }// GEN-LAST:event_jTable1MouseClicked

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_jButton1ActionPerformed

    private void jTextField3ActionPerformed(java.awt.event.ActionEvent evt) {// GEN-FIRST:event_jTextField3ActionPerformed
        // TODO add your handling code here:
    }// GEN-LAST:event_jTextField3ActionPerformed

    /**
     * Method untuk reset/clear semua field form
     */
    private void clearForm() {
        jDateChooser1.setDate(null);
        txtJumlah.setText("");
        cbKategori.setSelectedIndex(0);
        jTextArea1.setText("");
        transaksiTerpilih = null;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        // <editor-fold defaultstate="collapsed" desc=" Look and feel setting code
        // (optional) ">
        /*
         * If Nimbus (introduced in Java SE 6) is not available, stay with the default
         * look and feel.
         * For details see
         * http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AplikasiKeuanganPribadi.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AplikasiKeuanganPribadi.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AplikasiKeuanganPribadi.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AplikasiKeuanganPribadi.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
        // </editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AplikasiKeuanganPribadi().setVisible(true);
            }
        });
    }

    // Method untuk export dan import JSON
    private void exportToJson() {
        try {
            // Ambil semua data dari database
            List<Transaksi> semuaData = dataAccessObject.getAll();
            
            // Buat direktori database jika belum ada
            File direktori = new File("database");
            if (!direktori.exists()) {
                direktori.mkdir();
            }
            
            // Generate nama file dengan timestamp
            String namaFile = "database/transaksi_" + 
                            new SimpleDateFormat("yyyyMMdd_HHmmss").format(new java.util.Date()) + 
                            ".json";
            
            // Tulis data ke file JSON
            try (FileWriter fileWriter = new FileWriter(namaFile)) {
                gsonParser.toJson(semuaData, fileWriter);
            }
            
            JOptionPane.showMessageDialog(this,
                "Data berhasil diekspor ke:\n" + namaFile,
                "Ekspor Berhasil",
                JOptionPane.INFORMATION_MESSAGE);
                
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Gagal mengekspor data: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void importFromJson() {
        try {
            JFileChooser pemilihFile = new JFileChooser("database");
            pemilihFile.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                "File JSON", "json"));
            
            if (pemilihFile.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                File fileTerpilih = pemilihFile.getSelectedFile();
                
                // Baca file JSON
                try (FileReader fileReader = new FileReader(fileTerpilih)) {
                    java.lang.reflect.Type tipeList = new TypeToken<ArrayList<Transaksi>>(){}.getType();
                    List<Transaksi> dataImport = gsonParser.fromJson(fileReader, tipeList);
                    
                    if (dataImport == null || dataImport.isEmpty()) {
                        throw new Exception("File JSON kosong atau tidak valid");
                    }
                    
                    int jumlahBerhasil = 0;
                    int totalData = dataImport.size();
                    
                    // Import setiap transaksi
                    for (Transaksi itemTransaksi : dataImport) {
                        try {
                            dataAccessObject.insert(itemTransaksi);
                            jumlahBerhasil++;
                        } catch (Exception ex) {
                            System.err.println("Gagal import record: " + ex.getMessage());
                        }
                    }
                    
                    loadData(); // Refresh tampilan tabel
                    
                    JOptionPane.showMessageDialog(this,
                        String.format("Proses impor selesai!\nBerhasil: %d dari %d transaksi", 
                                    jumlahBerhasil, totalData),
                        "Impor Berhasil",
                        JOptionPane.INFORMATION_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                "Gagal mengimpor data: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnMuat;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUbah;
    private javax.swing.JComboBox<String> cbKategori;
    private javax.swing.JButton jButton1;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField txtJumlah;
    // End of variables declaration//GEN-END:variables
}
