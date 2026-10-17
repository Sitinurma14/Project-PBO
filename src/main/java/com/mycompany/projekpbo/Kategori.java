/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;

/**
 *
 * @author AXIOO
 */
public class Kategori {
    private String namaKategori;
    private String jenis; 

    public Kategori(String namaKategori, String jenis) {
        this.namaKategori = namaKategori;
        this.jenis = jenis;
    }

    public void tampilkanInfoKategori() {
        System.out.println("   [Kategori: " + namaKategori + " (" + jenis + ")]");
    }

    @Override
    public String toString() {
        return this.namaKategori;
    }
}
