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
        
        Civitas pengguna = new CatatanKeuangan("Siti Nurmawati", "Mahasiswa D3 Manajemen Informatika");
        pengguna.tampilkanIdentitas();
        
        if (pengguna instanceof Transaksi) {
            Transaksi t = (Transaksi) pengguna;
            System.out.println("\nSaldo Awal: Rp " + t.getSaldo());
            
            System.out.println("\nMELAKUKAN TRANSAKSI");
            t.tambahPemasukan("Uang Saku Bulan Ini", 500000);
            
            if (t instanceof CatatanKeuangan) {
                CatatanKeuangan ck = (CatatanKeuangan) t;
                ck.tambahPengeluaran("Beli Buku Kuliah", 75000);
                
                ck.tampilkanLaporan();
            }
        }
    }
}