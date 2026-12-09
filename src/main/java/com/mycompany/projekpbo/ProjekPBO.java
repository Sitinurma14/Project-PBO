/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projekpbo;

/**
 *
 * @author AXIOO
 */
public class ProjekPBO {

    public static void main(String[] args) {
        System.out.println("APLIKASI PENCATAT KEUANGAN PRIBADI\n");

        CatatanKeuangan pengguna = new CatatanKeuangan("Siti Nurmawati", "Mahasiswa D3 Manajemen Informatika");
        pengguna.tampilkanIdentitas();

        System.out.println("\n--- MELAKUKAN TRANSAKSI & PENGUJIAN EXCEPTION ---");

        pengguna.tambahPemasukan("Uang Saku Bulan Ini", 500000);
        pengguna.tambahPemasukan("Bonus Beasiswa", -50000);

        Kategori katBuku = new Kategori("Pendidikan", "Pengeluaran");
        Kategori katNongkrong = new Kategori("Hiburan", "Pengeluaran");

        pengguna.tambahPengeluaran("Beli Buku Kuliah", 75000, katBuku);
        pengguna.tambahPengeluaran("Beli Pulpen & Binder", 25000, katBuku);
        pengguna.tambahPengeluaran("Beli Laptop Baru", 10000000, katNongkrong);

        System.out.println("--- PENCARIAN KATEGORI (HASHMAP) ---");
        Kategori hasilCari = pengguna.cariKategori("pendidikan");
        if (hasilCari != null) {
            System.out.print("Kategori ditemukan: ");
            hasilCari.tampilkanInfoKategori();
        } else {
            System.out.println("Kategori tidak ditemukan.");
        }

        String namaFileSer = "catatan_keuangan.ser";
        pengguna.simpanKeFile(namaFileSer);

        pengguna.eksporRekapKeTxt("laporan_keuangan.txt");

        CatatanKeuangan dataDimuat = CatatanKeuangan.muatDariFile(namaFileSer);
        if (dataDimuat != null) {
            System.out.println("=== LAPORAN DARI HASIL DESERIALIZATION ===");
            dataDimuat.tampilkanLaporan();
        }
    }
}