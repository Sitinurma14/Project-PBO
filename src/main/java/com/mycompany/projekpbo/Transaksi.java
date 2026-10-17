/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;
import java.util.ArrayList;

/**
 *
 * @author AXIOO
 */
public abstract class Transaksi extends Civitas {
    protected int saldo;
    protected ArrayList<String> riwayat;
    
    public Transaksi(String nama, String statusPeran) {
        super(nama, statusPeran);
        this.saldo = 0;
        this.riwayat = new ArrayList<>();
    }
    
    public int getSaldo() {
        return this.saldo;
    }

    public void setSaldo(int saldo) {
        try {
            if (saldo >= 0) {
                this.saldo = saldo;
            } else {
                throw new IllegalArgumentException("Saldo tidak boleh negatif!");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
        }
    }

    public ArrayList<String> getRiwayat() {
        return this.riwayat;
    }

    public abstract void tampilkanLaporan();

    public void tambahPemasukan(String keterangan, int nominal) {
        try {
            if (nominal <= 0) {
                throw new IllegalArgumentException("Nominal pemasukan harus lebih dari 0!");
            }
            this.saldo += nominal;
            this.riwayat.add("[+] " + keterangan + " : Rp " + nominal);
            System.out.println("Berhasil menambahkan pemasukan sebesar Rp " + nominal);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR Pemasukan] " + e.getMessage());
        } finally {
            System.out.println("-> Proses validasi pemasukan selesai.\n");
        }
    }
}