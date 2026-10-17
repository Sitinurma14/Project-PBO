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

        pengguna.tambahPengeluaran("Beli Laptop Baru", 10000000, katNongkrong);

        pengguna.tampilkanLaporan();
    }
}
