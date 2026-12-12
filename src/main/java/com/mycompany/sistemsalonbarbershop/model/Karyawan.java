/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.model;

/**
 *
 * @author Lenovo
 */
import com.mycompany.sistemsalonbarbershop.model.Pelanggan;
import com.mycompany.sistemsalonbarbershop.model.Pekerja;
import com.mycompany.sistemsalonbarbershop.model.Orang;
import java.util.ArrayList;
import java.util.List;

public class Karyawan extends Orang implements Pekerja {
    protected String spesialisasi;
   
    private List<Layanan> daftarLayanan;

    public Karyawan(String nama, String spesialisasi) {
        super(nama);
        this.spesialisasi = spesialisasi;
        this.daftarLayanan = new ArrayList<>();
    }

    public String getSpesialisasi() {
        return spesialisasi;
    }

    public void setSpesialisasi(String spesialisasi) {
        this.spesialisasi = spesialisasi;
    }

    @Override
    public String getPeran() {
        return "Kapster (" + spesialisasi + ")";
    }

    @Override
    public void lakukanTugas() {
        System.out.println(nama + " sedang melayani pelanggan.");
    }

    public void tambahLayanan(Layanan layanan) {
        daftarLayanan.add(layanan);
    }

    public void tampilkanLayanan() {
        System.out.println("Daftar layanan yang dikuasai " + nama + ":");
        for (Layanan l : daftarLayanan) {
            System.out.println("- " + l.getNamaLayanan() + " (" + l.getDurasiMenit() + " menit)");
        }
    }

    public void melayani(Pelanggan pelanggan) {
        System.out.println(nama + " melayani " + pelanggan.getNama());
    }
}