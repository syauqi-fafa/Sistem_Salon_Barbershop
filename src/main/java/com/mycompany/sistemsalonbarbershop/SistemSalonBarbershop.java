/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemsalonbarbershop;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
    private TextArea outputArea;

    @Override
    public void start(Stage primaryStage) {

        
        pelanggan = new Pelanggan("Arvel", "084521367841");
        kapster = new Karyawan("Jean", "Potong Rambut Pria");
        manajer = new Manajer("Bu Rina", "Bandar Lampung");

        potongRambut = new Layanan("Potong Rambut", 35000, 30);
        creambath = new Layanan("Creambath", 45000, 50);

        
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

        dataGrid.addRow(0,
                new Label("Nama:"),
                new Label(pelanggan.getNama()));

        dataGrid.addRow(1,
                new Label("No. Hp:"),
                new Label(pelanggan.getNoTelepon()));

        dataGrid.addRow(2,
                new Label("Peran:"),
                new Label(pelanggan.getPeran()));

        dataGrid.addRow(3,
                new Label("Kapster:"),
                new Label(kapster.getNama()));

        dataGrid.addRow(4,
                new Label("Spesialisasi:"),
                new Label(kapster.getSpesialisasi()));

        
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

        
        TextField diskonField = new TextField();

        diskonField.setPromptText(
                "Masukkan diskon 0 - 50000"
        );

        diskonField.setPrefWidth(170);

        Button btnDiskon = new Button("Beri Diskon");

       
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
                12,
                new Label("INFORMASI PELANGGAN"),
                dataGrid,
                new Label("AKSI SALON"),
                buttonRow,
                activityRow,
                diskonRow,
                new Label("OUTPUT PROGRAM"),
                outputArea
        );

        content.setPadding(new Insets(20));

        BorderPane root = new BorderPane();

        VBox header = new VBox(5, title, subtitle);

        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(18));

        root.setTop(header);
        root.setCenter(content);

       
        Scene scene = new Scene(root, 760, 620);

        primaryStage.setTitle(
                "Praktikum 12 - JavaFX"
        );

        primaryStage.setScene(scene);

        primaryStage.show();
    }

    private void tampilkanData() {

        pelanggan.tampilkanIdentitas();

        outputArea.appendText(
                "=== DATA PELANGGAN ===\n"
        );

        outputArea.appendText(
                "Nama   : " + pelanggan.getNama() + "\n"
        );

        outputArea.appendText(
                "No. Hp : " + pelanggan.getNoTelepon() + "\n"
        );

        outputArea.appendText(
                "Peran  : " + pelanggan.getPeran() + "\n\n"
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
                pelanggan, kapster, potongRambut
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
                "Layanan   : " + potongRambut.getNamaLayanan() + "\n"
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

        } catch (NumberFormatException e) {

            outputArea.appendText(
                    "Input diskon harus berupa angka.\n\n"
            );

        } catch (DiskonTidakValidException e) {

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