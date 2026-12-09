/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;

import java.io.Serializable;

/**
 *
 * @author AXIOO
 */
public class Kategori implements Serializable {
    private static final long serialVersionUID = 1L;

    private String namaKategori;
    private String jenis;

    public Kategori(String namaKategori, String jenis) {
        this.namaKategori = namaKategori;
        this.jenis = jenis;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public String getJenis() {
        return jenis;
    }

    public void tampilkanInfoKategori() {
        System.out.println("   [Kategori: " + namaKategori + " (" + jenis + ")]");
    }

    @Override
    public String toString() {
        return this.namaKategori;
    }
}