/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemsalonbarbershop;

import java.util.ArrayList;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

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

        
        ArrayList<Pelanggan> daftarPelanggan = new ArrayList<>();

        
        Pelanggan pelanggan2 = new Pelanggan("Jaesly", "08139531520");
        Pelanggan pelanggan3 = new Pelanggan("Dimas", "081234567890");

        
        daftarPelanggan.add(pelanggan1);
        daftarPelanggan.add(pelanggan2);
        daftarPelanggan.add(pelanggan3);

        
        System.out.println("\n=== DAFTAR PELANGGAN ===");

        for (Pelanggan pelanggan : daftarPelanggan) {
            pelanggan.tampilkanIdentitas();
            System.out.println("No. Hp: " + pelanggan.getNoTelepon());
            System.out.println("--------------------");
        }

        System.out.println(
            "Jumlah pelanggan: " + daftarPelanggan.size()
        );

       
        HashMap<String, Integer> poinMember = new HashMap<>();

        
        poinMember.put(pelanggan1.getNoTelepon(), 100);
        poinMember.put(pelanggan2.getNoTelepon(), 80);
        poinMember.put(pelanggan3.getNoTelepon(), 60);

       
        System.out.println("\n=== POIN MEMBER ===");

        
        System.out.println(
            "Poin " + pelanggan1.getNama() + ": "
            + poinMember.get(pelanggan1.getNoTelepon())
        );

        
        poinMember.put(pelanggan1.getNoTelepon(), 150);

        
        System.out.println(
            "Poin setelah diperbarui: "
            + poinMember.get(pelanggan1.getNoTelepon())
        );

        
        System.out.println("\n=== MENGHAPUS DATA ===");

        
        daftarPelanggan.remove(pelanggan3);

     
        poinMember.remove(pelanggan3.getNoTelepon());

        
        System.out.println(
            "Jumlah pelanggan sekarang: "
            + daftarPelanggan.size()
        );

        System.out.println(
            "Jumlah data poin sekarang: "
            + poinMember.size()
        );
        
        System.out.println("\n=== MENYIMPAN FILE TEKS ===");

        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter("data_pelanggan.txt"))) {

            writer.write("DATA PELANGGAN");
            writer.newLine();

            writer.write("Nama   : " + pelanggan1.getNama());
            writer.newLine();

            writer.write("No. Hp : " + pelanggan1.getNoTelepon());
            writer.newLine();

            System.out.println("Data berhasil disimpan ke file.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan file: " + e.getMessage());
        }

        System.out.println("\n=== MEMBACA FILE TEKS ===");

        try (BufferedReader reader =
                new BufferedReader(new FileReader("data_pelanggan.txt"))) {

            String baris;

            while ((baris = reader.readLine()) != null) {
                System.out.println(baris);
            }

        } catch (IOException e) {
            System.out.println("Gagal membaca file: " + e.getMessage());
        }

        System.out.println("\n=== SERIALIZATION ===");

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream("pelanggan.ser"))) {

            output.writeObject(pelanggan1);

            System.out.println("Objek pelanggan berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan objek: " + e.getMessage());
        }

        
        System.out.println("\n=== DESERIALIZATION ===");

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream("pelanggan.ser"))) {

            Pelanggan data = (Pelanggan) input.readObject();

            System.out.println("Objek pelanggan berhasil dibaca.");
            data.tampilkanIdentitas();
            System.out.println("No. Hp: " + data.getNoTelepon());
            data.tampilkanKartuMember();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Gagal membaca objek: " + e.getMessage());
        }
    }
}