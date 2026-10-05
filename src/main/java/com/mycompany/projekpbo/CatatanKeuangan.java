/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;

/**
 *
 * @author AXIOO
 */
public class CatatanKeuangan extends Transaksi implements LaporanFinansial, Notifikasi {
    
    public CatatanKeuangan(String nama, String statusPeran) {
        super(nama, statusPeran);
    }
    
    @Override
    public void tampilkanIdentitas() {
        System.out.println("=== IDENTITAS PENGGUNA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("Peran : " + this.statusPeran);
    }

    @Override
    public void tampilkanLaporan() {
        cetakHeaderLaporan();
        
        if (riwayat.isEmpty()) {
            System.out.println("  Belum ada transaksi.");
        } else {
            for (String r : riwayat) {
                System.out.println("  " + r);
            }
        }
        
        cetakFooterLaporan(this.saldo);
    }
    
    @Override
    public void cetakHeaderLaporan() {
        System.out.println("\n==========================================");
        System.out.println("          LAPORAN KEUANGAN PRIBADI        ");
        System.out.println("==========================================");
    }

    @Override
    public void cetakFooterLaporan(int saldoAkhir) {
        System.out.println("------------------------------------------");
        System.out.println("Total Saldo Terkini: Rp " + saldoAkhir);
        System.out.println("==========================================\n");
    }

    @Override
    public void kirimPemberitahuan(String pesan) {
        System.out.println("[NOTIFIKASI SYSTEM] " + pesan);
    }
    
    @Override
    public void tambahPemasukan(String keterangan, int nominal) {
        if (nominal > 0) {
            this.saldo += nominal;
            this.riwayat.add("[+] (Catatan Mahasiswa) " + keterangan + " : Rp " + nominal);
            kirimPemberitahuan("Pemasukan berhasil dicatat senilai Rp " + nominal);
        }
    }
    
    public void tambahPengeluaran(String keterangan, int nominal) {
        if (nominal > 0 && nominal <= this.saldo) {
            this.saldo -= nominal;
            this.riwayat.add("[-] " + keterangan + " : Rp " + nominal);
            kirimPemberitahuan("Pengeluaran berhasil dicatat senilai Rp " + nominal);
        } else if (nominal > this.saldo) {
            kirimPemberitahuan("Gagal! Saldo Anda tidak mencukupi.");
        } else {
            kirimPemberitahuan("Nominal pengeluaran tidak valid!");
        }
    }
}