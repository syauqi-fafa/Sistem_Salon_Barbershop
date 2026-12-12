/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.controller;

import com.mycompany.sistemsalonbarbershop.model.*;
import com.mycompany.sistemsalonbarbershop.view.MainView;

import javafx.scene.control.Alert;
/**
 *
 * @author Lenovo
 */
public class MainController {

    private Pelanggan pelanggan;
    private final Karyawan kapster;
    private final Manajer manajer;

    private final Layanan potongRambut;
    private final Layanan creambath;

    private Layanan layananDipilih;
    private int poinMember;

    private final MainView view;

    public MainController(
            Pelanggan pelanggan,
            Karyawan kapster,
            Manajer manajer,
            Layanan potongRambut,
            Layanan creambath,
            MainView view) {

        this.pelanggan = pelanggan;
        this.kapster = kapster;
        this.manajer = manajer;
        this.potongRambut = potongRambut;
        this.creambath = creambath;
        this.view = view;

        this.layananDipilih = potongRambut;
        this.poinMember = 100;

        view.setPilihanLayanan(
            potongRambut.getNamaLayanan(),
            creambath.getNamaLayanan()
        );

        aturEvent();

        perbaruiInformasi();

        view.tampilkanKapster(
            kapster.getNama(),
            kapster.getSpesialisasi()
        );

        view.isiForm(
            pelanggan.getNama(),
            pelanggan.getNoTelepon(),
            layananDipilih.getNamaLayanan(),
            poinMember
        );
    }

    private void aturEvent() {

        view.getBtnSimpan().setOnAction(
            event -> simpanData()
        );

        view.getBtnReset().setOnAction(
            event -> resetForm()
        );

        view.getBtnData().setOnAction(
            event -> tampilkanData()
        );

        view.getBtnKartu().setOnAction(
            event -> tampilkanKartu()
        );

        view.getBtnLayanan().setOnAction(
            event -> tampilkanLayanan()
        );

        view.getBtnStruk().setOnAction(
            event -> cetakStruk()
        );

        view.getBtnMelayani().setOnAction(
            event -> tampilkanMelayani()
        );

        view.getBtnTugas().setOnAction(
            event -> tampilkanTugas()
        );

        view.getBtnJadwal().setOnAction(
            event -> tampilkanJadwal()
        );

        view.getBtnDiskon().setOnAction(
            event -> beriDiskon()
        );

        view.getBtnBersihkan().setOnAction(
            event -> view.clearOutput()
        );

        view.getDiskonField().setOnAction(
            event -> beriDiskon()
        );
    }

    private void perbaruiInformasi() {

        view.tampilkanInformasi(
            pelanggan.getNama(),
            pelanggan.getNoTelepon(),
            layananDipilih.getNamaLayanan(),
            poinMember,
            pelanggan.getPeran()
        );
    }

    private void simpanData() {

        String nama =
                view.getNamaInput().trim();

        String telepon =
                view.getTeleponInput().trim();

        String layanan =
                view.getLayananInput();

        String poinText =
                view.getPoinInput().trim();

        if (nama.isEmpty() ||
            telepon.isEmpty() ||
            layanan == null ||
            poinText.isEmpty()) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "Validasi Form",
                "Semua kolom wajib diisi."
            );

            view.setStatus(
                "Gagal: masih ada kolom kosong."
            );

            return;
        }

        if (!telepon.matches("\\d{10,13}")) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "No. Telepon Tidak Valid",
                "No. telepon harus berupa 10 sampai 13 digit angka."
            );

            view.setStatus(
                "Gagal: format no. telepon tidak valid."
            );

            return;
        }

        int poin;

        try {

            poin = Integer.parseInt(poinText);

        } catch (NumberFormatException e) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "Poin Tidak Valid",
                "Poin harus berupa bilangan bulat."
            );

            view.setStatus(
                "Gagal: poin bukan angka bulat."
            );

            return;
        }

        if (poin < 0 || poin > 1000) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "Poin Tidak Valid",
                "Poin harus di antara 0 dan 1000."
            );

            view.setStatus(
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

        view.isiForm(
            nama, telepon, layanan, poin
        );

        view.setStatus(
            "Data pelanggan berhasil disimpan."
        );

        view.appendOutput(
            "Data pelanggan " + nama +
            " berhasil disimpan.\n\n"
        );

        view.tampilkanAlert(
            Alert.AlertType.INFORMATION,
            "Berhasil",
            "Data pelanggan telah diperbarui."
        );
    }

    private void resetForm() {

        view.isiForm(
            pelanggan.getNama(),
            pelanggan.getNoTelepon(),
            layananDipilih.getNamaLayanan(),
            poinMember
        );

        view.setStatus(
            "Form dikembalikan ke data tersimpan."
        );
    }

    private void tampilkanData() {

        pelanggan.tampilkanIdentitas();

        view.appendOutput(
            "=== DATA PELANGGAN ===\n"
        );

        view.appendOutput(
            "Nama    : " +
            pelanggan.getNama() + "\n"
        );

        view.appendOutput(
            "No. Hp  : " +
            pelanggan.getNoTelepon() + "\n"
        );

        view.appendOutput(
            "Layanan : " +
            layananDipilih.getNamaLayanan() + "\n"
        );

        view.appendOutput(
            "Poin    : " +
            poinMember + "\n"
        );

        view.appendOutput(
            "Peran   : " +
            pelanggan.getPeran() + "\n\n"
        );
    }

    private void tampilkanKartu() {

        pelanggan.tampilkanKartuMember();

        view.appendOutput(
            "=== KARTU MEMBER SALON ===\n"
        );

        view.appendOutput(
            "Nomor Kartu: " +
            pelanggan.getNoTelepon() + "\n\n"
        );
    }

    private void tampilkanLayanan() {

        kapster.tampilkanLayanan();

        view.appendOutput(
            "=== DAFTAR LAYANAN ===\n"
        );

        view.appendOutput(
            potongRambut.getNamaLayanan() + " (Rp" +
            potongRambut.getHarga() + ", " +
            potongRambut.getDurasiMenit() + " menit)\n"
        );

        view.appendOutput(
            creambath.getNamaLayanan() + " (Rp" +
            creambath.getHarga() + ", " +
            creambath.getDurasiMenit() + " menit)\n\n"
        );
    }

    private void cetakStruk() {

        Transaksi transaksi = new Transaksi(
            pelanggan, kapster, layananDipilih
        );

        transaksi.cetakStruk();

        view.appendOutput(
            "=== STRUK TRANSAKSI ===\n"
        );

        view.appendOutput(
            "Pelanggan : " +
            pelanggan.getNama() + "\n"
        );

        view.appendOutput(
            "Kapster   : " +
            kapster.getNama() + "\n"
        );

        view.appendOutput(
            "Layanan   : " +
            layananDipilih.getNamaLayanan() + "\n"
        );

        view.appendOutput(
            "Total     : Rp" +
            transaksi.hitungTotal() + "\n\n"
        );
    }

    private void tampilkanMelayani() {

        kapster.melayani(pelanggan);

        view.appendOutput(
            kapster.getNama() + " melayani " +
            pelanggan.getNama() + ".\n\n"
        );
    }

    private void tampilkanTugas() {

        kapster.lakukanTugas();

        view.appendOutput(
            kapster.getNama() +
            " sedang melayani pelanggan.\n\n"
        );
    }

    private void tampilkanJadwal() {

        manajer.tampilkanJadwal();

        view.appendOutput(
            "Jadwal manajer berhasil ditampilkan.\n"
        );

        view.appendOutput(
            "Detail jadwal dapat dilihat pada Output NetBeans.\n\n"
        );
    }

    private void beriDiskon() {

        try {

            double diskon = Double.parseDouble(
                view.getDiskonInput().trim()
            );

            manajer.beriDiskon(
                pelanggan.getNama(), diskon
            );

            view.appendOutput(
                manajer.getNama() +
                " berhasil memberikan diskon Rp" +
                diskon + " kepada " +
                pelanggan.getNama() + ".\n\n"
            );

            view.clearDiskonInput();

        } catch (NumberFormatException e) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "Diskon Tidak Valid",
                "Diskon harus berupa angka 0 sampai 50000."
            );

            view.appendOutput(
                "Input diskon harus berupa angka.\n\n"
            );

        } catch (DiskonTidakValidException e) {

            view.tampilkanAlert(
                Alert.AlertType.WARNING,
                "Diskon Tidak Valid",
                e.getMessage()
            );

            view.appendOutput(
                "Gagal memberi diskon: " +
                e.getMessage() + "\n\n"
            );
        }
    }
}
