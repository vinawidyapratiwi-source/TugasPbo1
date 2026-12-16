
package com.mycompany.sistempengaduan.view;

import com.mycompany.sistempengaduan.controller.PengaduanController;
import com.mycompany.sistempengaduan.model.Pengaduan;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.Scene;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Alert;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.Separator;
import javafx.scene.control.ScrollPane;

import java.io.IOException;

public class HalamanPengaduan extends BorderPane {

    private PengaduanController controller;

    private TextField txtNama;
    private TextField txtNpm;
    private TextField txtProdi;
    private TextField txtFasilitas;
    private TextField txtNamaPetugas;
    private TextField txtJabatan;
    private TextArea txtDeskripsi;
    private TextField txtCari;

    private TableView<Pengaduan> tabelPengaduan;
    private ObservableList<Pengaduan> dataTabel;

    public HalamanPengaduan(PengaduanController controller) {

        this.controller = controller;
        this.dataTabel = FXCollections.observableArrayList();

        setPadding(new Insets(20));
        setStyle("-fx-background-color: #f4f6fb;");

        buatHeader();
        buatForm();
        buatTabel();
        buatTombol();

        try {
            controller.muatData();
            refreshTabel();
        } catch (IOException | ClassNotFoundException e) {
            tampilkanPesan(
                    Alert.AlertType.ERROR,
                    "Gagal Memuat Data",
                    e.getMessage()
            );
        }
    }

    // Membuat bagian judul
    private void buatHeader() {

        Label judul = new Label("SISTEM PENGADUAN FASILITAS");
        judul.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #243b64;"
        );

        Label subjudul = new Label(
                "Aplikasi Pengelolaan Data Pengaduan Fasilitas"
        );

        subjudul.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #68758b;"
        );

        VBox header = new VBox(7, judul, subjudul);
        header.setPadding(new Insets(0, 0, 20, 0));

        setTop(header);
    }

    // Membuat formulir pengaduan
    private void buatForm() {

        txtNama = new TextField();
        txtNpm = new TextField();
        txtProdi = new TextField();
        txtFasilitas = new TextField();
        txtNamaPetugas = new TextField();
        txtJabatan = new TextField();
        txtDeskripsi = new TextArea();

        txtNama.setPromptText("Masukkan nama pelapor");
        txtNpm.setPromptText("Masukkan NPM");
        txtProdi.setPromptText("Masukkan program studi");
        txtFasilitas.setPromptText("Contoh: LCD Proyektor");
        txtNamaPetugas.setPromptText("Nama petugas");
        txtJabatan.setPromptText("Jabatan petugas");
        txtDeskripsi.setPromptText("Tuliskan deskripsi pengaduan...");
        txtDeskripsi.setPrefRowCount(3);
        txtDeskripsi.setWrapText(true);

        GridPane form = new GridPane();
        form.setHgap(15);
        form.setVgap(12);
        form.setPadding(new Insets(15));

        tambahField(form, "Nama Pelapor", txtNama, 0, 0);
        tambahField(form, "NPM", txtNpm, 2, 0);
        tambahField(form, "Program Studi", txtProdi, 0, 1);
        tambahField(form, "Fasilitas", txtFasilitas, 2, 1);
        tambahField(form, "Nama Petugas", txtNamaPetugas, 0, 2);
        tambahField(form, "Jabatan", txtJabatan, 2, 2);

        Label labelDeskripsi = new Label("Deskripsi Pengaduan");
        form.add(labelDeskripsi, 0, 3);
        form.add(txtDeskripsi, 1, 3, 3, 1);

        ColumnConstraints kolomLabel = new ColumnConstraints();
        kolomLabel.setMinWidth(110);

        ColumnConstraints kolomInput = new ColumnConstraints();
        kolomInput.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
                kolomLabel, kolomInput,
                kolomLabel, kolomInput
        );

        VBox wadahForm = new VBox(10);
        Label judulForm = new Label("Formulir Pengaduan");
        judulForm.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;"
        );

        wadahForm.getChildren().addAll(judulForm, form);
        wadahForm.setPadding(new Insets(15));
        wadahForm.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;"
        );

        setCenter(wadahForm);
    }

    // Menambahkan label dan input ke formulir
    private void tambahField(
            GridPane form,
            String teks,
            TextField input,
            int kolom,
            int baris) {

        Label label = new Label(teks);
        form.add(label, kolom, baris);
        form.add(input, kolom + 1, baris);
        input.setMaxWidth(Double.MAX_VALUE);
    }

    // Membuat tabel pengaduan
    private void buatTabel() {

        tabelPengaduan = new TableView<>();
        tabelPengaduan.setItems(dataTabel);
        tabelPengaduan.getSelectionModel().setSelectionMode(
                SelectionMode.SINGLE
        );

        TableColumn<Pengaduan, String> kolomNama =
                new TableColumn<>("Nama");

        kolomNama.setCellValueFactory(
                new PropertyValueFactory<>("nama")
        );

        TableColumn<Pengaduan, String> kolomNpm =
                new TableColumn<>("NPM");

        kolomNpm.setCellValueFactory(
                new PropertyValueFactory<>("npm")
        );

        TableColumn<Pengaduan, String> kolomFasilitas =
                new TableColumn<>("Fasilitas");

        kolomFasilitas.setCellValueFactory(
                new PropertyValueFactory<>("fasilitas")
        );

        TableColumn<Pengaduan, String> kolomDeskripsi =
                new TableColumn<>("Deskripsi");

        kolomDeskripsi.setCellValueFactory(
                new PropertyValueFactory<>("deskripsi")
        );

        TableColumn<Pengaduan, String> kolomStatus =
                new TableColumn<>("Status");

        kolomStatus.setCellValueFactory(
                new PropertyValueFactory<>("status")
        );

        tabelPengaduan.getColumns().addAll(
                kolomNama,
                kolomNpm,
                kolomFasilitas,
                kolomDeskripsi,
                kolomStatus
        );

        tabelPengaduan.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        txtCari = new TextField();
        txtCari.setPromptText("Cari berdasarkan NPM");

        Button btnCari = new Button("Cari");
        btnCari.setOnAction(e -> cariData());

        Button btnTampil = new Button("Tampilkan Semua");
        btnTampil.setOnAction(e -> refreshTabel());

        HBox pencarian = new HBox(10, txtCari, btnCari, btnTampil);
        pencarian.setAlignment(Pos.CENTER_LEFT);

        Label judulTabel = new Label("Daftar Pengaduan");
        judulTabel.setStyle(
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;"
        );

        VBox bagianTabel = new VBox(
                12, judulTabel, pencarian, tabelPengaduan
        );

        bagianTabel.setPadding(new Insets(20, 0, 0, 0));
        VBox.setVgrow(tabelPengaduan, Priority.ALWAYS);

        setBottom(bagianTabel);
    }

    // Membuat tombol pengelolaan data
    private void buatTombol() {

        Button btnTambah = new Button("Tambah");
        Button btnProses = new Button("Proses");
        Button btnHapus = new Button("Hapus");
        Button btnSimpan = new Button("Simpan");
        Button btnMuat = new Button("Muat");

        btnTambah.setOnAction(e -> tambahData());
        btnProses.setOnAction(e -> prosesData());
        btnHapus.setOnAction(e -> hapusData());
        btnSimpan.setOnAction(e -> simpanData());
        btnMuat.setOnAction(e -> muatData());

        HBox tombol = new HBox(
                10, btnTambah, btnProses,
                btnHapus, btnSimpan, btnMuat
        );

        tombol.setAlignment(Pos.CENTER_LEFT);
        tombol.setPadding(new Insets(15, 0, 0, 0));

        // Tombol diletakkan di bawah formulir
        VBox konten = (VBox) getCenter();
        konten.getChildren().add(tombol);
    }

    // Menambahkan pengaduan baru
    private void tambahData() {

        try {
            controller.tambahPengaduan(
                    txtNama.getText(),
                    txtNpm.getText(),
                    txtProdi.getText(),
                    txtFasilitas.getText(),
                    txtDeskripsi.getText(),
                    txtNamaPetugas.getText(),
                    txtJabatan.getText()
            );

            refreshTabel();
            bersihkanForm();

            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data pengaduan berhasil ditambahkan."
            );

        } catch (IllegalArgumentException e) {
            tampilkanPesan(
                    Alert.AlertType.WARNING,
                    "Periksa Data",
                    e.getMessage()
            );
        }
    }

    // Mencari pengaduan berdasarkan NPM
    private void cariData() {

        String npm = txtCari.getText().trim();

        if (npm.isEmpty()) {
            tampilkanPesan(
                    Alert.AlertType.WARNING,
                    "Pencarian",
                    "Masukkan NPM terlebih dahulu."
            );
            return;
        }

        Pengaduan hasil = controller.cariPengaduan(npm);

        dataTabel.clear();

        if (hasil != null) {
            dataTabel.add(hasil);
        } else {
            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Hasil Pencarian",
                    "Data pengaduan tidak ditemukan."
            );
        }
    }

    // Memproses pengaduan yang dipilih
    private void prosesData() {

        Pengaduan dipilih =
                tabelPengaduan.getSelectionModel().getSelectedItem();

        if (dipilih == null) {
            tampilkanPesan(
                    Alert.AlertType.WARNING,
                    "Pilih Data",
                    "Pilih data pengaduan pada tabel."
            );
            return;
        }

        try {
            controller.prosesPengaduan(dipilih.getNpm());
            refreshTabel();

            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Pengaduan berhasil diproses."
            );

        } catch (IllegalArgumentException e) {
            tampilkanPesan(
                    Alert.AlertType.ERROR,
                    "Gagal",
                    e.getMessage()
            );
        }
    }

    // Menghapus pengaduan yang dipilih
    private void hapusData() {

        Pengaduan dipilih =
                tabelPengaduan.getSelectionModel().getSelectedItem();

        if (dipilih == null) {
            tampilkanPesan(
                    Alert.AlertType.WARNING,
                    "Pilih Data",
                    "Pilih data yang ingin dihapus."
            );
            return;
        }

        controller.hapusPengaduan(dipilih.getNpm());
        refreshTabel();

        tampilkanPesan(
                Alert.AlertType.INFORMATION,
                "Berhasil",
                "Data pengaduan berhasil dihapus."
        );
    }

    // Menyimpan data ke file
    private void simpanData() {

        try {
            controller.simpanData();

            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data berhasil disimpan."
            );

        } catch (IOException e) {
            tampilkanPesan(
                    Alert.AlertType.ERROR,
                    "Gagal Menyimpan",
                    e.getMessage()
            );
        }
    }

    // Memuat data dari file
    private void muatData() {

        try {
            controller.muatData();
            refreshTabel();

            tampilkanPesan(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Data berhasil dimuat."
            );

        } catch (IOException | ClassNotFoundException e) {
            tampilkanPesan(
                    Alert.AlertType.ERROR,
                    "Gagal Memuat",
                    e.getMessage()
            );
        }
    }

    // Memperbarui isi tabel
    private void refreshTabel() {
        dataTabel.setAll(controller.getDaftarPengaduan());
    }

    // Mengosongkan formulir
    private void bersihkanForm() {
        txtNama.clear();
        txtNpm.clear();
        txtProdi.clear();
        txtFasilitas.clear();
        txtDeskripsi.clear();
        txtNamaPetugas.clear();
        txtJabatan.clear();
    }

    // Menampilkan pesan
    private void tampilkanPesan(
            Alert.AlertType jenis,
            String judul,
            String pesan) {

        Alert alert = new Alert(jenis);
        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}
