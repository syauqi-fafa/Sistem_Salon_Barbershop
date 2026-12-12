/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.model;

import java.io.Serializable;

/**
 *
 * @author Lenovo
 */
public class KartuMember implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nomorKartu;

    public KartuMember(String nomorKartu) {
        this.nomorKartu = nomorKartu;
        System.out.println("Kartu member dengan nomor " + nomorKartu + " diterbitkan.");
    }

    public void tampilkanKartu() {
        System.out.println("=== Kartu Member Salon ===");
        System.out.println("Nomor: " + nomorKartu);
    }
}