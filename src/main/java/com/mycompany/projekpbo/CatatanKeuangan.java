/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AXIOO
 */
public class CatatanKeuangan extends Transaksi implements LaporanFinansial, Notifikasi {
  
    private List<Kategori> daftarKategori;
    
    public CatatanKeuangan(String nama, String statusPeran) {
        super(nama, statusPeran);
        this.daftarKategori = new ArrayList<>();
    }
    
    public void tambahKategori(Kategori kategori) {
        daftarKategori.add(kategori);
    }
    
    @Override
    public void tampilkanIdentitas() {
        System.out.println("=== IDENTITAS PENGGUNA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("Peran : " + this.statusPeran);
        System.out.println("Jumlah Kategori Terdaftar: " + daftarKategori.size());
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
        
        System.out.println("\n--- DAFTAR KATEGORI TERKAIT ---");
        for (Kategori k : daftarKategori) {
            k.tampilkanInfoKategori();
        }
        
        cetakFooterLaporan(this.saldo);
    }
    
    @Override
    public void cetakHeaderLaporan() {
        System.out.println("\n==========================================");
        System.out.println("        LAPORAN KEUANGAN PRIBADI          ");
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
        try {
            if (nominal <= 0) {
                throw new IllegalArgumentException("Nominal pemasukan tidak valid!");
            }
            this.saldo += nominal;
            this.riwayat.add("[+] (Catatan Mahasiswa) " + keterangan + " : Rp " + nominal);
            kirimPemberitahuan("Pemasukan berhasil dicatat senilai Rp " + nominal);
        } catch (IllegalArgumentException e) {
            kirimPemberitahuan("Gagal: " + e.getMessage());
        } finally {
            System.out.println("-> Eksekusi Pemasukan selesai.\n");
        }
    }

    public void tambahPengeluaran(String keterangan, int nominal, Kategori kategori) {
        try {
            if (nominal <= 0) {
                throw new IllegalArgumentException("Nominal pengeluaran harus lebih dari 0!");
            }
            if (nominal > this.saldo) {
                throw new SaldoTidakCukupException("Saldo Anda tidak mencukupi untuk transaksi ini!");
            }
            
            this.saldo -= nominal;
            this.riwayat.add("[-] " + keterangan + " (" + kategori + ") : Rp " + nominal);
            tambahKategori(kategori); 
            kirimPemberitahuan("Pengeluaran berhasil dicatat senilai Rp " + nominal);
            
        } catch (SaldoTidakCukupException e) {
            kirimPemberitahuan("GAGAL TRANSAKSI: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            kirimPemberitahuan("GAGAL VALIDASI: " + e.getMessage());
        } finally {
            System.out.println("-> Blok finally: Proses pengeluaran ('" + keterangan + "') diproses.\n");
        }
    }
}
