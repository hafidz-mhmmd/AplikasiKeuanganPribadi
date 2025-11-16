package view;

import database.DatabaseConnection;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JFileChooser;




public class KeuanganFrame extends javax.swing.JFrame {
    
    DefaultTableModel model;
    int editID = -1;

    // Data kategori
    String[] kategoriPemasukan = {"Gaji", "Bonus", "Investasi"};
    String[] kategoriPengeluaran = {"Makanan", "Transport", "Belanja", "Tagihan", "Hiburan", "Lainnya"};

    public KeuanganFrame() {
        initComponents();
        
        // Atur model JTable dengan kolom ID (disembunyikan)
        model = new DefaultTableModel(
            new Object[][]{},
            new String[]{"ID", "JENIS", "TANGGAL", "KATEGORI", "JUMLAH", "DESKRIPSI"}
        );
        tableTransaksi.setModel(model);

        // Sembunyikan kolom ID
        tableTransaksi.getColumnModel().getColumn(0).setMinWidth(0);
        tableTransaksi.getColumnModel().getColumn(0).setMaxWidth(0);
        tableTransaksi.getColumnModel().getColumn(0).setWidth(0);

        // Group RadioButton
        ButtonGroup group = new ButtonGroup();
        group.add(rbPemasukan);
        group.add(rbPengeluaran);

        // Default kategori
        updateKategoriComboBox(true);
        rbPemasukan.setSelected(true);
        
        // Load data dari database ke tabel
        loadDataToTable();
        
        // Pencarian otomatis saat mengetik
        jTextField1.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
        @Override
        public void insertUpdate(javax.swing.event.DocumentEvent e) { cariData(); }

        @Override
        public void removeUpdate(javax.swing.event.DocumentEvent e) { cariData(); }

        @Override
        public void changedUpdate(javax.swing.event.DocumentEvent e) { cariData(); }
    });

    }

    // UPDATE KATEGORI COMBOBOX
    private void updateKategoriComboBox(boolean isPemasukan) {
        cbKategori.removeAllItems();
        if (isPemasukan) {
            for (String item : kategoriPemasukan) cbKategori.addItem(item);
        } else {
            for (String item : kategoriPengeluaran) cbKategori.addItem(item);
        }
    }

    // LOAD DATA KE TABLE
    private void loadDataToTable() {
        model.setRowCount(0);

        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM transaksi ORDER BY id DESC")) {

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("jenis"),
                    rs.getString("tanggal"),
                    rs.getString("kategori"),
                    rs.getInt("jumlah"),
                    rs.getString("deskripsi")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal load data: " + e.getMessage());
        }

        // Hitung total setelah load
        hitungTotal();
    }

    // HITUNG TOTAL PEMASUKAN, PENGELUARAN, SALDO
    private void hitungTotal() {
        long totalPemasukan = 0;
        long totalPengeluaran = 0;

        for (int i = 0; i < model.getRowCount(); i++) {
            Object jenisObj = model.getValueAt(i, 1);
            Object jumlahObj = model.getValueAt(i, 4);

            if (jenisObj == null || jumlahObj == null) continue;

            String jenis = jenisObj.toString();
            long jumlah;
            try {
                // jumlah bisa int atau string, cast aman
                jumlah = Long.parseLong(jumlahObj.toString());
            } catch (Exception ex) {
                continue;
            }

            if ("Pemasukan".equalsIgnoreCase(jenis)) {
                totalPemasukan += jumlah;
            } else if ("Pengeluaran".equalsIgnoreCase(jenis)) {
                totalPengeluaran += jumlah;
            }
        }

        long saldo = totalPemasukan - totalPengeluaran;

        // Format number with grouping (1.000.000)
        NumberFormat nf = NumberFormat.getInstance(new Locale("id","ID"));
        lblTotalPemasukan.setText(nf.format(totalPemasukan));
        lblTotalPengeluaran.setText(nf.format(totalPengeluaran));
        lblSaldo.setText(nf.format(saldo));
    }

    private void cariData() {
    String keyword = jTextField1.getText().trim();

    if (keyword.isEmpty()) {
        loadDataToTable();
        return;
    }

    model.setRowCount(0);

    String sql = "SELECT * FROM transaksi WHERE "
            + "jenis LIKE ? OR "
            + "tanggal LIKE ? OR "
            + "kategori LIKE ? OR "
            + "jumlah LIKE ? OR "
            + "deskripsi LIKE ? "
            + "ORDER BY id DESC";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        String like = "%" + keyword + "%";

        ps.setString(1, like);
        ps.setString(2, like);
        ps.setString(3, like);
        ps.setString(4, like);
        ps.setString(5, like);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            model.addRow(new Object[]{
                rs.getInt("id"),
                rs.getString("jenis"),
                rs.getString("tanggal"),
                rs.getString("kategori"),
                rs.getInt("jumlah"),
                rs.getString("deskripsi")
            });
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error pencarian: " + e.getMessage());
    }
    // Hitung dan update total setelah load data
    hitungTotal();
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        cbKategori = new javax.swing.JComboBox<>();
        btnTambah = new javax.swing.JButton();
        btnEdit = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnExportJson = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTransaksi = new javax.swing.JTable();
        btnImport = new javax.swing.JButton();
        dateChooser = new com.toedter.calendar.JDateChooser();
        rbPemasukan = new javax.swing.JRadioButton();
        rbPengeluaran = new javax.swing.JRadioButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        lblTotalPemasukan = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        lblTotalPengeluaran = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtDeskripsi = new javax.swing.JTextArea();
        jLabel13 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        btnKeluar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(5, 128, 185));
        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("APLIKASI KEUANGAN PRIBADI");
        jPanel1.add(jLabel1);

        jPanel2.setBackground(new java.awt.Color(153, 204, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel2.setText("Tanggal      :");

        jLabel3.setText("Kategori      :");

        jLabel4.setText("Jumlah (Rp) :");

        jLabel5.setText("Jenis           :");

        txtJumlah.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtJumlahKeyTyped(evt);
            }
        });

        btnTambah.setText("TAMBAH");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnEdit.setText("EDIT");
        btnEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditActionPerformed(evt);
            }
        });

        btnHapus.setText("HAPUS");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnExportJson.setText("EXPORT");
        btnExportJson.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportJsonActionPerformed(evt);
            }
        });

        tableTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "JENIS", "TANGGAL", "KATEGORI", "JUMLAH (Rp)", "DESKRIPSI"
            }
        ));
        jScrollPane1.setViewportView(tableTransaksi);

        btnImport.setText("IMPORT");
        btnImport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImportActionPerformed(evt);
            }
        });

        rbPemasukan.setText("Pemasukan");
        rbPemasukan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPemasukanActionPerformed(evt);
            }
        });

        rbPengeluaran.setText("Pengeluaran");
        rbPengeluaran.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPengeluaranActionPerformed(evt);
            }
        });

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));

        jLabel6.setText("📈 Total Pemasukan");

        lblTotalPemasukan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblTotalPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalPemasukan, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));

        jLabel7.setText("📉 Total Pengeluaran");

        lblTotalPengeluaran.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7)
                .addGap(23, 23, 23))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTotalPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblTotalPengeluaran, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel8.setText("💵 Saldo Akhir");

        lblSaldo.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(lblSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addComponent(jLabel8)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        jLabel12.setText("Deskripsi :");

        txtDeskripsi.setColumns(20);
        txtDeskripsi.setRows(5);
        jScrollPane2.setViewportView(txtDeskripsi);

        jLabel13.setText("Cari :");

        btnKeluar.setText("KELUAR");
        btnKeluar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKeluarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addGap(18, 18, 18)
                                .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel5))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(15, 15, 15)
                                        .addComponent(rbPemasukan))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 565, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addComponent(btnTambah, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnEdit, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnHapus, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnExportJson, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnImport, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnKeluar)))
                        .addContainerGap())))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(64, 64, 64)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(rbPengeluaran)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 39, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel12)
                            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(48, 48, 48)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(60, 60, 60))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(rbPemasukan)
                    .addComponent(rbPengeluaran))
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(dateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnTambah)
                            .addComponent(btnHapus)
                            .addComponent(btnEdit)
                            .addComponent(btnExportJson)
                            .addComponent(btnImport)
                            .addComponent(btnKeluar)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
    // Jika sedang dalam mode edit, jangan izinkan tambah
        if (editID != -1) {
            JOptionPane.showMessageDialog(this, "Sedang dalam mode edit. Selesaikan edit atau batalkan terlebih dahulu.");
            return;
        }

        String jenis = rbPemasukan.isSelected() ? "Pemasukan" : "Pengeluaran";
        String kategori = cbKategori.getSelectedItem() != null ? cbKategori.getSelectedItem().toString() : "";

        if (dateChooser.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Pilih tanggal terlebih dahulu!");
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String tanggal = sdf.format(dateChooser.getDate());

        String jumlahText = txtJumlah.getText().trim();
        if (jumlahText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Masukkan jumlah!");
            return;
        }
        // Hapus karakter bukan digit (misal titik/komma)
        jumlahText = jumlahText.replaceAll("[^0-9]", "");
        if (jumlahText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Jumlah tidak valid!");
            return;
        }

        int jumlah;
        try {
            jumlah = Integer.parseInt(jumlahText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah terlalu besar atau tidak valid!");
            return;
        }

        String deskripsi = txtDeskripsi.getText();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO transaksi (jenis, tanggal, kategori, jumlah, deskripsi) VALUES (?, ?, ?, ?, ?)"
             )) {

            ps.setString(1, jenis);
            ps.setString(2, tanggal);
            ps.setString(3, kategori);
            ps.setInt(4, jumlah);
            ps.setString(5, deskripsi);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");

            // Bersihkan form
            txtJumlah.setText("");
            txtDeskripsi.setText("");
            dateChooser.setDate(new Date());

            loadDataToTable();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + e.getMessage());
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditActionPerformed
    // Jika belum dalam mode edit -> ambil data baris dan masukkan ke form
        if (editID == -1) {
            int row = tableTransaksi.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Pilih data yang akan diedit!");
                return;
            }

            Object idObj = tableTransaksi.getValueAt(row, 0);
            if (idObj == null) {
                JOptionPane.showMessageDialog(this, "ID tidak ditemukan di tabel!");
                return;
            }

            editID = Integer.parseInt(idObj.toString());

            // Ambil nilai
            String jenis = tableTransaksi.getValueAt(row, 1).toString();
            String tanggal = tableTransaksi.getValueAt(row, 2).toString();
            String kategori = tableTransaksi.getValueAt(row, 3).toString();
            String jumlah = tableTransaksi.getValueAt(row, 4).toString();
            String deskripsi = tableTransaksi.getValueAt(row, 5).toString();

            // Set nilai ke input
            if (jenis.equalsIgnoreCase("Pemasukan")) {
                rbPemasukan.setSelected(true);
                updateKategoriComboBox(true);
            } else {
                rbPengeluaran.setSelected(true);
                updateKategoriComboBox(false);
            }

            cbKategori.setSelectedItem(kategori);
            txtJumlah.setText(jumlah);
            txtDeskripsi.setText(deskripsi);

            try {
                java.util.Date date = new SimpleDateFormat("yyyy-MM-dd").parse(tanggal);
                dateChooser.setDate(date);
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Ubah tombol menjadi mode SIMPAN, matikan tombol tambah
            btnEdit.setText("SIMPAN");
            btnTambah.setEnabled(false);

        } else {
            // Mode SIMPAN: simpan perubahan ke DB
            String jenis = rbPemasukan.isSelected() ? "Pemasukan" : "Pengeluaran";
            String kategori = cbKategori.getSelectedItem() != null ? cbKategori.getSelectedItem().toString() : "";

            if (dateChooser.getDate() == null) {
                JOptionPane.showMessageDialog(this, "Pilih tanggal terlebih dahulu!");
                return;
            }
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String tanggal = sdf.format(dateChooser.getDate());

            String jumlahText = txtJumlah.getText().trim();
            jumlahText = jumlahText.replaceAll("[^0-9]", "");
            if (jumlahText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Jumlah tidak valid!");
                return;
            }

            int jumlah;
            try {
                jumlah = Integer.parseInt(jumlahText);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Jumlah tidak valid!");
                return;
            }

            String deskripsi = txtDeskripsi.getText();

            try (Connection conn = DatabaseConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(
                     "UPDATE transaksi SET jenis=?, tanggal=?, kategori=?, jumlah=?, deskripsi=? WHERE id=?"
                 )) {

                ps.setString(1, jenis);
                ps.setString(2, tanggal);
                ps.setString(3, kategori);
                ps.setInt(4, jumlah);
                ps.setString(5, deskripsi);
                ps.setInt(6, editID);

                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");

                // Reset mode edit
                editID = -1;
                btnEdit.setText("EDIT");
                btnTambah.setEnabled(true);

                // Bersihkan form
                txtJumlah.setText("");
                txtDeskripsi.setText("");
                dateChooser.setDate(new Date());

                loadDataToTable();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Gagal update: " + e.getMessage());
            }
        }// TODO add your handling code here:
    }//GEN-LAST:event_btnEditActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        int row = tableTransaksi.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data yang akan dihapus!");
            return;
        }

        int id = Integer.parseInt(tableTransaksi.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(this, "Hapus data ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM transaksi WHERE id=?")) {

            ps.setInt(1, id);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!");

            loadDataToTable();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal hapus: " + e.getMessage());
        }// TODO add your handling code here:
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnExportJsonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportJsonActionPerformed
    JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Simpan sebagai TXT");
    
    int result = chooser.showSaveDialog(this);
    if (result == JFileChooser.APPROVE_OPTION) {

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".txt")) {
            file = new File(file.getAbsolutePath() + ".txt");
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {

            for (int i = 0; i < model.getRowCount(); i++) {
                String jenis = model.getValueAt(i, 1).toString();
                String tanggal = model.getValueAt(i, 2).toString();
                String kategori = model.getValueAt(i, 3).toString();
                String jumlah = model.getValueAt(i, 4).toString();
                String deskripsi = model.getValueAt(i, 5).toString();

                // ID tidak diexport
                bw.write(jenis + "|" + tanggal + "|" + kategori + "|" + jumlah + "|" + deskripsi);
                bw.newLine();
            }

            JOptionPane.showMessageDialog(this, "Export TXT berhasil!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal export: " + e.getMessage());
        }
    }
            // TODO add your handling code here:
    }//GEN-LAST:event_btnExportJsonActionPerformed

    private void rbPemasukanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPemasukanActionPerformed
    updateKategoriComboBox(true);        // TODO add your handling code here:
    }//GEN-LAST:event_rbPemasukanActionPerformed

    private void btnImportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImportActionPerformed
       JFileChooser chooser = new JFileChooser();
    chooser.setDialogTitle("Pilih file TXT untuk import");

    int result = chooser.showOpenDialog(this);
    if (result != JFileChooser.APPROVE_OPTION) return;

    File file = chooser.getSelectedFile();

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {

        String line;
        Connection conn = DatabaseConnection.getConnection();

        while ((line = br.readLine()) != null) {

            String[] parts = line.split("\\|");

            if (parts.length < 5) continue;

            String jenis = parts[0];
            String tanggal = parts[1];
            String kategori = parts[2];
            int jumlah = Integer.parseInt(parts[3]);
            String deskripsi = parts[4];

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO transaksi (jenis, tanggal, kategori, jumlah, deskripsi) VALUES (?, ?, ?, ?, ?)"
            );

            ps.setString(1, jenis);
            ps.setString(2, tanggal);
            ps.setString(3, kategori);
            ps.setInt(4, jumlah);
            ps.setString(5, deskripsi);
            ps.executeUpdate();
        }

        JOptionPane.showMessageDialog(this, "Import TXT berhasil!");

        loadDataToTable();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Gagal import: " + e.getMessage());
    } // TODO add your handling code here:
    }//GEN-LAST:event_btnImportActionPerformed

    private void rbPengeluaranActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPengeluaranActionPerformed
    updateKategoriComboBox(false);        // TODO add your handling code here:
    }//GEN-LAST:event_rbPengeluaranActionPerformed

    private void btnKeluarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKeluarActionPerformed
        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Yakin ingin keluar dari aplikasi?",
            "Konfirmasi Keluar",
            JOptionPane.YES_NO_OPTION
    );

    if (confirm == JOptionPane.YES_OPTION) {
        System.exit(0);
    }      // TODO add your handling code here:
    }//GEN-LAST:event_btnKeluarActionPerformed

    private void txtJumlahKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtJumlahKeyTyped
        char c = evt.getKeyChar();
    if (!Character.isDigit(c)) {
        evt.consume();
    }        // TODO add your handling code here:
    }//GEN-LAST:event_txtJumlahKeyTyped

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(KeuanganFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(KeuanganFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(KeuanganFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(KeuanganFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new KeuanganFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnEdit;
    private javax.swing.JButton btnExportJson;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnImport;
    private javax.swing.JButton btnKeluar;
    private javax.swing.JButton btnTambah;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JComboBox<String> cbKategori;
    private com.toedter.calendar.JDateChooser dateChooser;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JLabel lblTotalPemasukan;
    private javax.swing.JLabel lblTotalPengeluaran;
    private javax.swing.JRadioButton rbPemasukan;
    private javax.swing.JRadioButton rbPengeluaran;
    private javax.swing.JTable tableTransaksi;
    private javax.swing.JTextArea txtDeskripsi;
    private javax.swing.JTextField txtJumlah;
    // End of variables declaration//GEN-END:variables
}
