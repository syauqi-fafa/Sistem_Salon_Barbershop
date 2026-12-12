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
public abstract class Orang implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String nama;

    public Orang(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public abstract String getPeran();

    public void tampilkanIdentitas() {
        System.out.println("Nama  : " + nama);
        System.out.println("Peran : " + getPeran());
    }
}