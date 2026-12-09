/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projekpbo;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author AXIOO
 */
public class CatatanKeuangan extends Transaksi implements LaporanFinansial, Notifikasi {

    private static final long serialVersionUID = 1L;

    private List<Kategori> daftarKategori;

    private HashMap<String, Kategori> petaKategori;

    private HashMap<String, Integer> totalPerKategori;

    public CatatanKeuangan(String nama, String statusPeran) {
        super(nama, statusPeran);
        this.daftarKategori = new ArrayList<>();
        this.petaKategori = new HashMap<>();
        this.totalPerKategori = new HashMap<>();
    }

    public void tambahKategori(Kategori kategori) {
        if (kategori == null) {
            return;
        }
        String key = kategori.getNamaKategori().toLowerCase();

        if (!petaKategori.containsKey(key)) {
            petaKategori.put(key, kategori);
            daftarKategori.add(kategori);
            totalPerKategori.putIfAbsent(kategori.getNamaKategori(), 0);
        }
    }

    public Kategori cariKategori(String namaKategori) {
        if (namaKategori == null) {
            return null;
        }
        return petaKategori.get(namaKategori.toLowerCase());
    }

    public void simpanKeFile(String namaFile) {
        try (FileOutputStream fos = new FileOutputStream(namaFile);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(this);
            kirimPemberitahuan("Data berhasil disimpan ke file '" + namaFile + "'.");
        } catch (IOException e) {
            kirimPemberitahuan("Gagal menyimpan ke file: " + e.getMessage());
        } finally {
            System.out.println("-> Proses File I/O (Simpan .ser) selesai.\n");
        }
    }

    public static CatatanKeuangan muatDariFile(String namaFile) {
        try (FileInputStream fis = new FileInputStream(namaFile);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            Object obj = ois.readObject();
            if (obj instanceof CatatanKeuangan) {
                System.out.println("[FILE I/O] Data berhasil dimuat dari '" + namaFile + "'.");
                return (CatatanKeuangan) obj;
            }
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("[ERROR FILE I/O] Gagal memuat file: " + e.getMessage());
        } finally {
            System.out.println("-> Proses File I/O (Muat .ser) selesai.\n");
        }
        return null;
    }

    public void eksporRekapKeTxt(String namaFileTxt) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(namaFileTxt))) {
            writer.write("==========================================");
            writer.newLine();
            writer.write("        LAPORAN KEUANGAN PRIBADI          ");
            writer.newLine();
            writer.write("==========================================");
            writer.newLine();
            writer.write("Nama  : " + this.nama);
            writer.newLine();
            writer.write("Peran : " + this.statusPeran);
            writer.newLine();
            writer.newLine();

            writer.write("--- RIWAYAT TRANSAKSI ---");
            writer.newLine();
            if (riwayat.isEmpty()) {
                writer.write("  Belum ada transaksi.");
                writer.newLine();
            } else {
                for (String r : riwayat) {
                    writer.write("  " + r);
                    writer.newLine();
                }
            }

            writer.newLine();
            writer.write("--- DAFTAR KATEGORI TERKAIT ---");
            writer.newLine();
            if (daftarKategori.isEmpty()) {
                writer.write("  Belum ada kategori.");
                writer.newLine();
            } else {
                for (Kategori k : daftarKategori) {
                    writer.write("  [Kategori: " + k.getNamaKategori() + " (" + k.getJenis() + ")]");
                    writer.newLine();
                }
            }

            writer.newLine();
            writer.write("--- REKAP PENGELUARAN PER KATEGORI ---");
            writer.newLine();
            if (totalPerKategori.isEmpty()) {
                writer.write("  Belum ada pengeluaran berkategori.");
                writer.newLine();
            } else {
                for (Map.Entry<String, Integer> entry : totalPerKategori.entrySet()) {
                    writer.write("  " + entry.getKey() + " : Rp " + entry.getValue());
                    writer.newLine();
                }
            }

            writer.newLine();
            writer.write("------------------------------------------");
            writer.newLine();
            writer.write("Total Saldo Terkini: Rp " + this.saldo);
            writer.newLine();
            writer.write("==========================================");
            writer.newLine();

            kirimPemberitahuan("Rekap berhasil diekspor ke file teks '" + namaFileTxt + "'.");
        } catch (IOException e) {
            kirimPemberitahuan("Gagal mengekspor ke file .txt: " + e.getMessage());
        } finally {
            System.out.println("-> Proses File I/O (Ekspor .txt) selesai.\n");
        }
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
        if (daftarKategori.isEmpty()) {
            System.out.println("  Belum ada kategori.");
        } else {
            for (Kategori k : daftarKategori) {
                k.tampilkanInfoKategori();
            }
        }

        System.out.println("\n--- REKAP PENGELUARAN PER KATEGORI ---");
        if (totalPerKategori.isEmpty()) {
            System.out.println("  Belum ada pengeluaran berkategori.");
        } else {
            for (Map.Entry<String, Integer> entry : totalPerKategori.entrySet()) {
                System.out.println("  " + entry.getKey() + " : Rp " + entry.getValue());
            }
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
            String namaKat = kategori.getNamaKategori();
            int totalSebelumnya = totalPerKategori.getOrDefault(namaKat, 0);
            totalPerKategori.put(namaKat, totalSebelumnya + nominal);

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