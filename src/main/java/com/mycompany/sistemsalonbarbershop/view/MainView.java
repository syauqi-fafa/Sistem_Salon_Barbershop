/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

/**
 *
 * @author Lenovo
 */
public class MainView {

    private final BorderPane root;

    private final Label namaInfo = new Label();
    private final Label teleponInfo = new Label();
    private final Label layananInfo = new Label();
    private final Label poinInfo = new Label();
    private final Label peranInfo = new Label();
    private final Label kapsterInfo = new Label();
    private final Label spesialisasiInfo = new Label();

    private final TextField namaField = new TextField();
    private final TextField teleponField = new TextField();
    private final TextField poinField = new TextField();
    private final TextField diskonField = new TextField();

    private final ComboBox<String> layananBox =
            new ComboBox<>();

    private final TextArea outputArea = new TextArea();

    private final Label statusLabel = new Label(
        "Lengkapi form, lalu tekan Simpan Data."
    );

    private final Button btnSimpan =
            new Button("Simpan Data");

    private final Button btnReset =
            new Button("Reset Form");

    private final Button btnData =
            new Button("Tampilkan Data");

    private final Button btnKartu =
            new Button("Tampilkan Kartu Member");

    private final Button btnLayanan =
            new Button("Daftar Layanan");

    private final Button btnStruk =
            new Button("Cetak Struk");

    private final Button btnMelayani =
            new Button("Kapster Melayani");

    private final Button btnTugas =
            new Button("Tugas Kapster");

    private final Button btnJadwal =
            new Button("Jadwal Manajer");

    private final Button btnDiskon =
            new Button("Beri Diskon");

    private final Button btnBersihkan =
            new Button("Bersihkan Output");

    public MainView() {

        root = new BorderPane();

        root.setStyle(
            "-fx-background-color: #F3F6FA;"
        );


        Label brand = new Label(
            "PORTAL SALON"
        );

        brand.setStyle(
            "-fx-text-fill: #99F6E4;" +
            "-fx-font-size: 11px;" +
            "-fx-font-weight: bold;"
        );

        Label title = new Label(
            "Sistem Salon Barbershop"
        );

        title.setStyle(
            "-fx-text-fill: white;" +
            "-fx-font-size: 23px;" +
            "-fx-font-weight: bold;"
        );

        Label subtitle = new Label(
            "Pengelolaan Data Pelanggan dan Aktivitas Salon"
        );

        subtitle.setStyle(
            "-fx-text-fill: #D4E4EC;" +
            "-fx-font-size: 12px;"
        );

        VBox header = new VBox(
            7, brand, title, subtitle
        );

        header.setPadding(new Insets(24));

        header.setStyle(
            "-fx-background-color: #153B50;" +
            "-fx-background-radius: 14;"
        );


        VBox infoCard = buatKartu(
            "INFORMASI PELANGGAN"
        );

        GridPane dataGrid = new GridPane();

        dataGrid.setHgap(18);
        dataGrid.setVgap(12);

        tambahBarisInfo(
            dataGrid, 0, "Nama", namaInfo
        );

        tambahBarisInfo(
            dataGrid, 1, "No. Hp", teleponInfo
        );

        tambahBarisInfo(
            dataGrid, 2, "Layanan", layananInfo
        );

        tambahBarisInfo(
            dataGrid, 3, "Poin Member", poinInfo
        );

        tambahBarisInfo(
            dataGrid, 4, "Peran", peranInfo
        );

        tambahBarisInfo(
            dataGrid, 5, "Kapster", kapsterInfo
        );

        tambahBarisInfo(
            dataGrid, 6, "Spesialisasi", spesialisasiInfo
        );

        infoCard.getChildren().add(dataGrid);


        VBox formCard = buatKartu(
            "FORM INPUT PELANGGAN"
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

        GridPane formGrid = new GridPane();

        formGrid.setHgap(15);
        formGrid.setVgap(12);

        ColumnConstraints labelColumn =
                new ColumnConstraints(120);

        ColumnConstraints inputColumn =
                new ColumnConstraints();

        inputColumn.setHgrow(Priority.ALWAYS);

        formGrid.getColumnConstraints().addAll(
            labelColumn, inputColumn
        );

        formGrid.addRow(
            0, new Label("Nama:"), namaField
        );

        formGrid.addRow(
            1, new Label("No. Hp:"), teleponField
        );

        formGrid.addRow(
            2, new Label("Layanan:"), layananBox
        );

        formGrid.addRow(
            3, new Label("Poin Member:"), poinField
        );

        namaField.setMaxWidth(Double.MAX_VALUE);
        teleponField.setMaxWidth(Double.MAX_VALUE);
        poinField.setMaxWidth(Double.MAX_VALUE);
        layananBox.setMaxWidth(Double.MAX_VALUE);

        aturGayaInput(namaField);
        aturGayaInput(teleponField);
        aturGayaInput(poinField);
        aturGayaInput(layananBox);

        btnSimpan.setStyle(
            "-fx-background-color: #0D9488;" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 9 18;"
        );

        btnReset.setStyle(
            "-fx-background-color: #E2E8F0;" +
            "-fx-text-fill: #334155;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 9 18;"
        );

        statusLabel.setWrapText(true);

        statusLabel.setStyle(
            "-fx-text-fill: #0F766E;" +
            "-fx-background-color: #EAF7F5;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 9;"
        );

        HBox formButtons = new HBox(
            10, btnSimpan, btnReset
        );

        formCard.getChildren().addAll(
            formGrid, formButtons, statusLabel
        );

        VBox aksiCard = buatKartu(
            "AKTIVITAS SALON"
        );

        FlowPane actionButtons = new FlowPane(8, 8);

        actionButtons.getChildren().addAll(
            btnData,
            btnKartu,
            btnLayanan,
            btnStruk,
            btnMelayani,
            btnTugas,
            btnJadwal
        );

        aturGayaTombol(btnData);
        aturGayaTombol(btnKartu);
        aturGayaTombol(btnLayanan);
        aturGayaTombol(btnStruk);
        aturGayaTombol(btnMelayani);
        aturGayaTombol(btnTugas);
        aturGayaTombol(btnJadwal);

        diskonField.setPromptText(
            "Masukkan diskon 0 - 50000"
        );

        diskonField.setPrefWidth(200);

        aturGayaInput(diskonField);

        aturGayaTombol(btnDiskon);

        HBox diskonRow = new HBox(
            10,
            new Label("Diskon (Rp):"),
            diskonField,
            btnDiskon
        );

        diskonRow.setAlignment(Pos.CENTER_LEFT);

        aksiCard.getChildren().addAll(
            actionButtons, diskonRow
        );

        VBox outputCard = buatKartu(
            "OUTPUT PROGRAM"
        );

        outputArea.setEditable(false);
        outputArea.setWrapText(true);
        outputArea.setPrefRowCount(7);

        outputArea.setStyle(
            "-fx-control-inner-background: #F8FAFC;" +
            "-fx-border-color: #E2E8F0;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );

        aturGayaTombol(btnBersihkan);

        outputCard.getChildren().addAll(
            outputArea, btnBersihkan
        );

        VBox content = new VBox(
            16,
            header,
            infoCard,
            formCard,
            aksiCard,
            outputCard
        );

        content.setPadding(new Insets(22));
        content.setMaxWidth(1000);

        ScrollPane scrollPane =
                new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
            "-fx-background: #F3F6FA;" +
            "-fx-background-color: #F3F6FA;"
        );

        root.setCenter(scrollPane);
    }

    private VBox buatKartu(String judul) {

        VBox card = new VBox(14);

        card.setPadding(new Insets(18));

        card.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: #E2E8F0;" +
            "-fx-border-radius: 14;" +
            "-fx-effect: dropshadow(gaussian, " +
            "rgba(15,23,42,0.06),10,0,0,3);"
        );

        Label heading = new Label(judul);

        heading.setStyle(
            "-fx-text-fill: #153B50;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        card.getChildren().add(heading);

        return card;
    }

    private void tambahBarisInfo(
            GridPane grid,
            int baris,
            String teks,
            Label value) {

        Label label = new Label(teks);

        label.setStyle(
            "-fx-text-fill: #64748B;" +
            "-fx-font-weight: bold;"
        );

        value.setStyle(
            "-fx-text-fill: #153B50;" +
            "-fx-font-weight: bold;"
        );

        grid.addRow(baris, label, value);
    }

    private void aturGayaInput(Control input) {

        input.setStyle(
            "-fx-background-color: #F8FAFC;" +
            "-fx-border-color: #CBD5E1;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 8;"
        );
    }

    private void aturGayaTombol(Button tombol) {

        tombol.setStyle(
            "-fx-background-color: #EAF2F8;" +
            "-fx-text-fill: #153B50;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 9 14;"
        );
    }

    public Parent getRoot() {
        return root;
    }

    public String getNamaInput() {
        return namaField.getText();
    }

    public String getTeleponInput() {
        return teleponField.getText();
    }

    public String getLayananInput() {
        return layananBox.getValue();
    }

    public String getPoinInput() {
        return poinField.getText();
    }

    public String getDiskonInput() {
        return diskonField.getText();
    }

    public void setPilihanLayanan(String... pilihan) {
        layananBox.getItems().setAll(pilihan);
    }

    public void tampilkanInformasi(
            String nama,
            String telepon,
            String layanan,
            int poin,
            String peran) {

        namaInfo.setText(nama);
        teleponInfo.setText(telepon);
        layananInfo.setText(layanan);
        poinInfo.setText(String.valueOf(poin));
        peranInfo.setText(peran);
    }

    public void tampilkanKapster(
            String nama,
            String spesialisasi) {

        kapsterInfo.setText(nama);
        spesialisasiInfo.setText(spesialisasi);
    }

    public void isiForm(
            String nama,
            String telepon,
            String layanan,
            int poin) {

        namaField.setText(nama);
        teleponField.setText(telepon);
        layananBox.setValue(layanan);
        poinField.setText(String.valueOf(poin));
    }

    public void setStatus(String pesan) {
        statusLabel.setText(pesan);
    }

    public void appendOutput(String teks) {
        outputArea.appendText(teks);
    }

    public void clearOutput() {
        outputArea.clear();
    }

    public void clearDiskonInput() {
        diskonField.clear();
    }

    public void tampilkanAlert(
            Alert.AlertType type,
            String judul,
            String pesan) {

        Alert alert = new Alert(type);

        alert.setTitle(judul);
        alert.setHeaderText(null);
        alert.setContentText(pesan);

        alert.showAndWait();
    }

    public Button getBtnSimpan() {
        return btnSimpan;
    }

    public Button getBtnReset() {
        return btnReset;
    }

    public Button getBtnData() {
        return btnData;
    }

    public Button getBtnKartu() {
        return btnKartu;
    }

    public Button getBtnLayanan() {
        return btnLayanan;
    }

    public Button getBtnStruk() {
        return btnStruk;
    }

    public Button getBtnMelayani() {
        return btnMelayani;
    }

    public Button getBtnTugas() {
        return btnTugas;
    }

    public Button getBtnJadwal() {
        return btnJadwal;
    }

    public Button getBtnDiskon() {
        return btnDiskon;
    }

    public Button getBtnBersihkan() {
        return btnBersihkan;
    }

    public TextField getDiskonField() {
        return diskonField;
    }
}
