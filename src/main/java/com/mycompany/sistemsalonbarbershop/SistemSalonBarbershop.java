/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemsalonbarbershop;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 *
 * @author Lenovo
 */
public class SistemSalonBarbershop extends Application {

    private Pelanggan pelanggan;
    private Karyawan kapster;
    private Manajer manajer;
    private Layanan potongRambut;
    private Layanan creambath;
    private Layanan layananDipilih;
    private int poinMember;
    private TextArea outputArea;

    private Label namaInfo, teleponInfo, layananInfo, poinInfo, peranInfo;
    private TextField namaField, teleponField, poinField, diskonField;
    private ComboBox<String> layananBox;

    @Override
    public void start(Stage primaryStage) {

        
        pelanggan = new Pelanggan("Arvel", "084521367841");
        kapster = new Karyawan("Jean", "Potong Rambut Pria");
        manajer = new Manajer("Bu Rina", "Bandar Lampung");

        potongRambut = new Layanan("Potong Rambut", 35000, 30);
        creambath = new Layanan("Creambath", 45000, 50);

        layananDipilih = potongRambut;
        poinMember = 100;

       
        kapster.tambahLayanan(potongRambut);
        kapster.tambahLayanan(creambath);

        
        Label title = new Label(
                "SISTEM SALON BARBERSHOP"
        );

        Label subtitle = new Label(
                "Data Pelanggan dan Aktivitas Salon"
        );

      
        GridPane dataGrid = new GridPane();

        dataGrid.setHgap(12);
        dataGrid.setVgap(8);

        namaInfo = new Label();
        teleponInfo = new Label();
        layananInfo = new Label();
        poinInfo = new Label();
        peranInfo = new Label();

        dataGrid.addRow(0,
                new Label("Nama:"), namaInfo);

        dataGrid.addRow(1,
                new Label("No. Hp:"), teleponInfo);

        dataGrid.addRow(2,
                new Label("Layanan:"), layananInfo);

        dataGrid.addRow(3,
                new Label("Poin Member:"), poinInfo);

        dataGrid.addRow(4,
                new Label("Peran:"), peranInfo);

        dataGrid.addRow(5,
                new Label("Kapster:"),
                new Label(kapster.getNama()));

        dataGrid.addRow(6,
                new Label("Spesialisasi:"),
                new Label(kapster.getSpesialisasi()));

        perbaruiInformasi();

        
        namaField = new TextField(pelanggan.getNama());

        teleponField = new TextField(pelanggan.getNoTelepon());

        poinField = new TextField(
                String.valueOf(poinMember)
        );

        namaField.setPromptText(
                "Masukkan nama pelanggan"
        );

        teleponField.setPromptText(
                "Masukkan no. telepon (angka)"
        );

        poinField.setPromptText(
                "Masukkan poin member"
        );

        layananBox = new ComboBox<>();

        layananBox.getItems().addAll(
                potongRambut.getNamaLayanan(),
                creambath.getNamaLayanan()
        );

        layananBox.setValue(layananDipilih.getNamaLayanan());

        layananBox.setMaxWidth(Double.MAX_VALUE);

        GridPane formGrid = new GridPane();

        formGrid.setHgap(12);
        formGrid.setVgap(8);

        formGrid.addRow(0,
                new Label("Nama:"), namaField);

        formGrid.addRow(1,
                new Label("No. Hp:"), teleponField);

        formGrid.addRow(2,
                new Label("Layanan:"), layananBox);

        formGrid.addRow(3,
                new Label("Poin Member:"), poinField);

        Button btnSimpan = new Button("Simpan Data");

        Button btnReset = new Button("Reset Form");

        Label statusLabel = new Label(
                "Lengkapi form, lalu tekan Simpan Data."
        );

        statusLabel.setWrapText(true);

        HBox formButtons = new HBox(
                10, btnSimpan, btnReset
        );

        
        Button btnData = new Button("Tampilkan Data");
        Button btnKartu = new Button("Tampilkan Kartu Member");
        Button btnLayanan = new Button("Daftar Layanan");
        Button btnStruk = new Button("Cetak Struk");
        Button btnMelayani = new Button("Kapster Melayani");
        Button btnTugas = new Button("Tugas Kapster");
        Button btnJadwal = new Button("Jadwal Manajer");

        outputArea = new TextArea();

        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(8);

        
        diskonField = new TextField();

        diskonField.setPromptText(
                "Masukkan diskon 0 - 50000"
        );

        diskonField.setPrefWidth(170);

        Button btnDiskon = new Button("Beri Diskon");

        Button btnBersihkan = new Button("Bersihkan Output");

        
        btnData.setOnAction(
                event -> tampilkanData()
        );

        btnKartu.setOnAction(
                event -> tampilkanKartu()
        );

        btnLayanan.setOnAction(
                event -> tampilkanLayanan()
        );

        btnStruk.setOnAction(
                event -> cetakStruk()
        );

        btnMelayani.setOnAction(
                event -> tampilkanMelayani()
        );

        btnTugas.setOnAction(
                event -> tampilkanTugas()
        );

        btnJadwal.setOnAction(
                event -> tampilkanJadwal()
        );

        btnDiskon.setOnAction(
                event -> beriDiskon(diskonField.getText())
        );

        btnSimpan.setOnAction(
                event -> simpanData(statusLabel)
        );

        btnReset.setOnAction(
                event -> resetForm(statusLabel)
        );

        btnBersihkan.setOnAction(
                event -> outputArea.clear()
        );

        
        diskonField.setOnAction(
                event -> beriDiskon(diskonField.getText())
        );

       
        HBox buttonRow = new HBox(
                8, btnData, btnKartu, btnLayanan, btnStruk
        );

        HBox activityRow = new HBox(
                8, btnMelayani, btnTugas, btnJadwal
        );

        HBox diskonRow = new HBox(
                8,
                new Label("Diskon (Rp):"),
                diskonField,
                btnDiskon
        );

        VBox content = new VBox(
                11,
                new Label("INFORMASI PELANGGAN"),
                dataGrid,

                new Label("FORM INPUT PELANGGAN"),
                formGrid,
                formButtons,
                statusLabel,

                new Label("AKSI SALON"),
                buttonRow,
                activityRow,
                diskonRow,

                new Label("OUTPUT PROGRAM"),
                outputArea,
                btnBersihkan
        );

        content.setPadding(new Insets(20));

        BorderPane root = new BorderPane();

        VBox header = new VBox(5, title, subtitle);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18));

        root.setTop(header);
        root.setCenter(new ScrollPane(content));

        
        Scene scene = new Scene(root, 850, 740);

        primaryStage.setTitle(
                "Praktikum 14 - GUI Interaktif"
        );

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private void perbaruiInformasi() {

        namaInfo.setText(pelanggan.getNama());

        teleponInfo.setText(pelanggan.getNoTelepon());

        layananInfo.setText(layananDipilih.getNamaLayanan());

        poinInfo.setText(
                String.valueOf(poinMember)
        );

        peranInfo.setText(pelanggan.getPeran());
    }

    private void simpanData(Label statusLabel) {

        String nama = namaField.getText().trim();

        String telepon = teleponField.getText().trim();

        String layanan = layananBox.getValue();

        String poinText = poinField.getText().trim();

       
        if (nama.isEmpty() || telepon.isEmpty()
                || layanan == null || poinText.isEmpty()) {

            tampilkanPeringatan(
                    "Validasi Form",
                    "Semua kolom wajib diisi."
            );

            statusLabel.setText(
                    "Gagal: masih ada kolom kosong."
            );

            return;
        }

        
        if (!telepon.matches("\\d{10,13}")) {

            tampilkanPeringatan(
                    "No. Telepon Tidak Valid",
                    "No. telepon harus berupa 10 sampai 13 digit angka."
            );

            statusLabel.setText(
                    "Gagal: format no. telepon tidak valid."
            );

            return;
        }

        
        int poin;

        try {

            poin = Integer.parseInt(poinText);

        } catch (NumberFormatException e) {

            tampilkanPeringatan(
                    "Poin Tidak Valid",
                    "Poin harus berupa bilangan bulat."
            );

            statusLabel.setText(
                    "Gagal: poin bukan angka bulat."
            );

            return;
        }

        
        if (poin < 0 || poin > 1000) {

            tampilkanPeringatan(
                    "Poin Tidak Valid",
                    "Poin harus di antara 0 dan 1000."
            );

            statusLabel.setText(
                    "Gagal: poin di luar batas."
            );

            return;
        }

        
        pelanggan = new Pelanggan(
                nama, telepon
        );

        if (layanan.equals(creambath.getNamaLayanan())) {
            layananDipilih = creambath;
        } else {
            layananDipilih = potongRambut;
        }

        poinMember = poin;

        perbaruiInformasi();

        statusLabel.setText(
                "Data pelanggan berhasil disimpan."
        );

        outputArea.appendText(
                "Data pelanggan " + nama +
                " berhasil disimpan.\n\n"
        );

        Alert sukses = new Alert(
                Alert.AlertType.INFORMATION
        );

        sukses.setTitle("Berhasil");

        sukses.setHeaderText(null);

        sukses.setContentText(
                "Data pelanggan telah diperbarui."
        );

        sukses.showAndWait();
    }

    private void resetForm(Label statusLabel) {

        namaField.setText(pelanggan.getNama());

        teleponField.setText(pelanggan.getNoTelepon());

        layananBox.setValue(layananDipilih.getNamaLayanan());

        poinField.setText(
                String.valueOf(poinMember)
        );

        statusLabel.setText(
                "Form dikembalikan ke data tersimpan."
        );
    }

    private void tampilkanPeringatan(
            String judul, String pesan) {

        Alert peringatan = new Alert(
                Alert.AlertType.WARNING
        );

        peringatan.setTitle(judul);

        peringatan.setHeaderText(
                "Input tidak valid"
        );

        peringatan.setContentText(pesan);

        peringatan.showAndWait();
    }

    private void tampilkanData() {

        pelanggan.tampilkanIdentitas();

        outputArea.appendText(
                "=== DATA PELANGGAN ===\n"
        );

        outputArea.appendText(
                "Nama    : " + pelanggan.getNama() + "\n"
        );

        outputArea.appendText(
                "No. Hp  : " + pelanggan.getNoTelepon() + "\n"
        );

        outputArea.appendText(
                "Layanan : " + layananDipilih.getNamaLayanan() + "\n"
        );

        outputArea.appendText(
                "Poin    : " + poinMember + "\n"
        );

        outputArea.appendText(
                "Peran   : " + pelanggan.getPeran() + "\n\n"
        );
    }

    private void tampilkanKartu() {

        pelanggan.tampilkanKartuMember();

        outputArea.appendText(
                "=== KARTU MEMBER SALON ===\n"
        );

        
        outputArea.appendText(
                "Nomor Kartu: " + pelanggan.getNoTelepon() + "\n\n"
        );
    }

    private void tampilkanLayanan() {

        kapster.tampilkanLayanan();

        outputArea.appendText(
                "=== DAFTAR LAYANAN ===\n"
        );

        outputArea.appendText(
                potongRambut.getNamaLayanan() + " (Rp"
                + potongRambut.getHarga() + ", "
                + potongRambut.getDurasiMenit() + " menit)\n"
        );

        outputArea.appendText(
                creambath.getNamaLayanan() + " (Rp"
                + creambath.getHarga() + ", "
                + creambath.getDurasiMenit() + " menit)\n\n"
        );
    }

    private void cetakStruk() {

        Transaksi transaksi = new Transaksi(
                pelanggan, kapster, layananDipilih
        );

        transaksi.cetakStruk();

        outputArea.appendText(
                "=== STRUK TRANSAKSI ===\n"
        );

        outputArea.appendText(
                "Pelanggan : " + pelanggan.getNama() + "\n"
        );

        outputArea.appendText(
                "Kapster   : " + kapster.getNama() + "\n"
        );

        outputArea.appendText(
                "Layanan   : " + layananDipilih.getNamaLayanan() + "\n"
        );

        outputArea.appendText(
                "Total     : Rp" + transaksi.hitungTotal() + "\n\n"
        );
    }

    private void tampilkanMelayani() {

        kapster.melayani(pelanggan);

        outputArea.appendText(
                kapster.getNama() + " melayani "
                + pelanggan.getNama() + ".\n\n"
        );
    }

    private void tampilkanTugas() {

        kapster.lakukanTugas();

        outputArea.appendText(
                kapster.getNama()
                + " sedang melayani pelanggan.\n\n"
        );
    }

    private void tampilkanJadwal() {

        manajer.tampilkanJadwal();

        outputArea.appendText(
                "Jadwal manajer berhasil ditampilkan.\n"
        );

        outputArea.appendText(
                "Detail jadwal dapat dilihat pada Output NetBeans.\n\n"
        );
    }

    private void beriDiskon(String inputDiskon) {

        try {

            double diskon = Double.parseDouble(
                    inputDiskon.trim()
            );

            manajer.beriDiskon(
                    pelanggan.getNama(), diskon
            );

            outputArea.appendText(
                    manajer.getNama()
                    + " berhasil memberikan diskon Rp" + diskon
                    + " kepada " + pelanggan.getNama() + ".\n\n"
            );

            
            diskonField.clear();

        } catch (NumberFormatException e) {

            tampilkanPeringatan(
                    "Diskon Tidak Valid",
                    "Diskon harus berupa angka 0 sampai 50000."
            );

            outputArea.appendText(
                    "Input diskon harus berupa angka.\n\n"
            );

        } catch (DiskonTidakValidException e) {

            tampilkanPeringatan(
                    "Diskon Tidak Valid",
                    e.getMessage()
            );

            outputArea.appendText(
                    "Gagal memberi diskon: "
                    + e.getMessage() + "\n\n"
            );
        }
    }

    public static void main(String[] args) {

        launch(args);
    }
}