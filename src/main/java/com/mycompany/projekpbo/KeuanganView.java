package com.mycompany.projekpbo;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class KeuanganView {

    private final Stage primaryStage;
    private final Scene scene;

    private final Label lblSaldo;
    private final Label lblStatusValidasi;
    private final TextField txtKeterangan;
    private final TextField txtNominal;
    private final ComboBox<String> cmbJenis;
    private final TextField txtKategori;

    private final Button btnTambah;
    private final Button btnReset;
    private final Button btnSimpanSer;
    private final Button btnMuatSer;
    private final Button btnEksporTxt;
    private final TextArea areaLaporan;

    public KeuanganView(Stage primaryStage) {
        this.primaryStage = primaryStage;

        Label lblJudul = new Label("Aplikasi Pencatat Keuangan Pribadi (JavaFX - MVC)");
        lblJudul.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        lblSaldo = new Label("Saldo Saat Ini: Rp 0");
        lblSaldo.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");

        lblStatusValidasi = new Label("Status: Siap menerima input transaksi.");
        lblStatusValidasi.setStyle("-fx-text-fill: #2b547e;");

        txtKeterangan = new TextField();
        txtKeterangan.setPromptText("Contoh: Beli Buku Kuliah / Uang Saku");
        txtKeterangan.setPrefWidth(260);

        txtNominal = new TextField();
        txtNominal.setPromptText("Contoh: 50000");
        txtNominal.setPrefWidth(260);

        cmbJenis = new ComboBox<>();
        cmbJenis.getItems().addAll("Pengeluaran", "Pemasukan");
        cmbJenis.setValue("Pengeluaran");
        cmbJenis.setPrefWidth(260);

        txtKategori = new TextField();
        txtKategori.setPromptText("Contoh: Pendidikan, Konsumsi, Hiburan");
        txtKategori.setPrefWidth(260);

        btnTambah = new Button("Tambah Transaksi");
        btnReset = new Button("Reset Form");
        btnSimpanSer = new Button("Simpan (.ser)");
        btnMuatSer = new Button("Muat (.ser)");
        btnEksporTxt = new Button("Ekspor (.txt)");

        areaLaporan = new TextArea();
        areaLaporan.setEditable(false);
        areaLaporan.setPrefRowCount(12);

        GridPane formGrid = new GridPane();
        formGrid.setHgap(10);
        formGrid.setVgap(10);
        formGrid.setPadding(new Insets(6, 0, 6, 0));

        formGrid.add(new Label("Keterangan:"), 0, 0);
        formGrid.add(txtKeterangan, 1, 0);

        formGrid.add(new Label("Nominal (Rp):"), 0, 1);
        formGrid.add(txtNominal, 1, 1);

        formGrid.add(new Label("Jenis Transaksi:"), 0, 2);
        formGrid.add(cmbJenis, 1, 2);

        formGrid.add(new Label("Kategori:"), 0, 3);
        formGrid.add(txtKategori, 1, 3);

        HBox barisAksiUtama = new HBox(10, btnTambah, btnReset);
        barisAksiUtama.setAlignment(Pos.CENTER_LEFT);

        HBox barisFileIO = new HBox(10, btnSimpanSer, btnMuatSer, btnEksporTxt);
        barisFileIO.setAlignment(Pos.CENTER_LEFT);

        VBox root = new VBox(
                10,
                lblJudul,
                lblSaldo,
                new Separator(),
                formGrid,
                barisAksiUtama,
                lblStatusValidasi,
                new Separator(),
                barisFileIO,
                new Label("Ringkasan / Log:"),
                areaLaporan
        );
        root.setPadding(new Insets(16));

        this.scene = new Scene(root, 520, 560);
        this.primaryStage.setTitle("ProjekPBO - JavaFX MVC");
        this.primaryStage.setScene(this.scene);
    }

    public void tampilkan() {
        primaryStage.show();
    }

    public void perbaruiTampilan(int saldo, Iterable<String> riwayat) {
        lblSaldo.setText("Saldo Saat Ini: Rp " + saldo);
        areaLaporan.setText("Riwayat Transaksi:\n");
        boolean kosong = true;
        for (String item : riwayat) {
            areaLaporan.appendText("  " + item + "\n");
            kosong = false;
        }
        if (kosong) {
            areaLaporan.appendText("  (Belum ada transaksi)\n");
        }
    }

    public void setStatusSukses(String pesan, String logTambahan) {
        lblStatusValidasi.setStyle("-fx-text-fill: #1e7e34;");
        lblStatusValidasi.setText("Status: " + pesan);
        if (logTambahan != null && !logTambahan.isEmpty()) {
            areaLaporan.appendText("\n" + logTambahan);
        }
    }

    public void setStatusInfo(String pesan) {
        lblStatusValidasi.setStyle("-fx-text-fill: #2b547e;");
        lblStatusValidasi.setText("Status: " + pesan);
    }

    public void tampilkanPeringatan(String judul, String pesan) {
        lblStatusValidasi.setStyle("-fx-text-fill: #b02a37;");
        lblStatusValidasi.setText("Status: " + pesan);
        areaLaporan.appendText("\n[PERINGATAN] " + pesan);

        Alert alert = new Alert(AlertType.WARNING);
        alert.initOwner(primaryStage);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public void tampilkanInfo(String judul, String pesan) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.initOwner(primaryStage);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }

    public void aturModeKategori(boolean isPemasukan) {
        txtKategori.setDisable(isPemasukan);
        if (isPemasukan) {
            txtKategori.clear();
            txtKategori.setPromptText("Tidak diperlukan untuk Pemasukan");
        } else {
            txtKategori.setPromptText("Contoh: Pendidikan, Konsumsi, Hiburan");
        }
    }

    public void bersihkanForm(boolean resetJenis) {
        txtKeterangan.clear();
        txtNominal.clear();
        if (resetJenis) {
            txtKategori.clear();
            cmbJenis.setValue("Pengeluaran");
            aturModeKategori(false);
        } else if (!"Pemasukan".equals(cmbJenis.getValue())) {
            txtKategori.clear();
        }
        txtKeterangan.requestFocus();
    }

    public String getKeteranganInput() {
        return txtKeterangan.getText().trim();
    }

    public String getNominalInput() {
        return txtNominal.getText().trim();
    }

    public String getJenisInput() {
        return cmbJenis.getValue();
    }

    public String getKategoriInput() {
        return txtKategori.getText().trim();
    }

    public void fokusKeterangan() {
        txtKeterangan.requestFocus();
    }

    public void fokusNominal(boolean pilihSemua) {
        if (pilihSemua) {
            txtNominal.selectAll();
        }
        txtNominal.requestFocus();
    }

    public void fokusKategori() {
        txtKategori.requestFocus();
    }

    public Button getBtnTambah() {
        return btnTambah;
    }

    public Button getBtnReset() {
        return btnReset;
    }

    public Button getBtnSimpanSer() {
        return btnSimpanSer;
    }

    public Button getBtnMuatSer() {
        return btnMuatSer;
    }

    public Button getBtnEksporTxt() {
        return btnEksporTxt;
    }

    public ComboBox<String> getCmbJenis() {
        return cmbJenis;
    }

    public TextField getTxtKeterangan() {
        return txtKeterangan;
    }

    public TextField getTxtNominal() {
        return txtNominal;
    }

    public TextField getTxtKategori() {
        return txtKategori;
    }
}
