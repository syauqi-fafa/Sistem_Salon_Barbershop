/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.model;

import com.mycompany.sistemsalonbarbershop.model.PemberiDiskon;
import com.mycompany.sistemsalonbarbershop.model.Pekerja;
import com.mycompany.sistemsalonbarbershop.model.Orang;

/**
 *
 * @author Lenovo
 */
public class Manajer extends Orang implements Pekerja, PemberiDiskon {
    private String cabang;

    public Manajer(String nama, String cabang) {
        super(nama);
        this.cabang = cabang;
    }

    @Override
    public String getPeran() {
        return "Manajer cabang " + cabang;
    }

    @Override
    public void lakukanTugas() {
        System.out.println(nama + " mengawasi operasional cabang " + cabang + ".");
    }

    @Override
    public void tampilkanJadwal() {
        System.out.println("Jadwal " + nama + ": Senin - Minggu, 08.00 - 21.00");
    }

    @Override
    public void beriDiskon(String namaPelanggan, double diskon)
            throws DiskonTidakValidException {
        if (diskon < 0 || diskon > DISKON_MAKSIMAL) {
            throw new DiskonTidakValidException(
                "Diskon Rp" + diskon + " tidak valid untuk " + namaPelanggan
                + ". Diskon harus di antara Rp0 - Rp" + DISKON_MAKSIMAL + ".");
        }
        System.out.println(nama + " memberi diskon Rp" + diskon + " kepada " + namaPelanggan);
    }

    public void beriDiskon(String namaPelanggan, double diskon, String alasan)
            throws DiskonTidakValidException {
        beriDiskon(namaPelanggan, diskon);
        System.out.println("Alasan: " + alasan);
    }
}