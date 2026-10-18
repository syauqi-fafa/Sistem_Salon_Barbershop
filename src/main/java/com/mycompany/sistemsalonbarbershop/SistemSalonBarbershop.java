/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemsalonbarbershop;

/**
 *
 * @author Lenovo
 */
public class SistemSalonBarbershop {

    public static void main(String[] args) {
     
        Pelanggan pelanggan1 = new Pelanggan("Arvel", "084521367841");
        pelanggan1.tampilkanIdentitas();
        pelanggan1.tampilkanKartuMember(); 

        System.out.println();

        Karyawan kapster1 = new Karyawan("Jean", "Potong Rambut Pria");

        Layanan potongRambut = new Layanan("Potong Rambut", 35000, 30);
        Layanan creambath = new Layanan("Creambath", 45000, 50);
        kapster1.tambahLayanan(potongRambut);
        kapster1.tambahLayanan(creambath);
        kapster1.tampilkanLayanan();

        System.out.println();

        kapster1.melayani(pelanggan1);

        System.out.println();

        Manajer manajer = new Manajer("Bu Rina", "Bandar Lampung");
        try {
            manajer.beriDiskon(pelanggan1.getNama(), 20000);
            manajer.beriDiskon(pelanggan1.getNama(), 70000, "Pelanggan ulang tahun"); // tidak valid
        } catch (DiskonTidakValidException e) {
            System.out.println("Gagal memberi diskon: " + e.getMessage());
        } finally {
            System.out.println("Proses pemberian diskon selesai.");
        }

        System.out.println();

        Transaksi transaksi1 = new Transaksi(pelanggan1, kapster1, potongRambut);
        transaksi1.cetakStruk();
    }
}