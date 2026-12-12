/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemsalonbarbershop.model;

import com.mycompany.sistemsalonbarbershop.model.Orang;

/**
 *
 * @author Lenovo
 */
public class Pelanggan extends Orang {
    private String noTelepon;
    
    private final KartuMember kartu;

    public Pelanggan(String nama, String noTelepon) {
        super(nama);
        this.noTelepon = noTelepon;
        this.kartu = new KartuMember(noTelepon); 
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }

    @Override
    public String getPeran() {
        return "Pelanggan";
    }

    public void tampilkanKartuMember() {
        kartu.tampilkanKartu();
    }
}