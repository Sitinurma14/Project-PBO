package com.mycompany.projekpbo;

public class KeuanganController {

    private static final String FILE_SER = "catatan_keuangan.ser";
    private static final String FILE_TXT = "laporan_keuangan.txt";

    private CatatanKeuangan model;
    private final KeuanganView view;

    public KeuanganController(CatatanKeuangan model, KeuanganView view) {
        this.model = model;
        this.view = view;
        inisialisasiEvent();
        sinkronkanTampilan();
    }

    private void inisialisasiEvent() {
        view.getCmbJenis().setOnAction(e -> {
            boolean isPemasukan = "Pemasukan".equals(view.getJenisInput());
            view.aturModeKategori(isPemasukan);
        });

        view.getBtnTambah().setOnAction(e -> tambahTransaksi());
        view.getTxtKeterangan().setOnAction(e -> tambahTransaksi());
        view.getTxtNominal().setOnAction(e -> tambahTransaksi());
        view.getTxtKategori().setOnAction(e -> tambahTransaksi());

        view.getBtnReset().setOnAction(e -> {
            view.bersihkanForm(true);
            view.setStatusInfo("Form input telah dikosongkan.");
        });

        view.getBtnSimpanSer().setOnAction(e -> simpanData());
        view.getBtnMuatSer().setOnAction(e -> muatData());
        view.getBtnEksporTxt().setOnAction(e -> eksporLaporan());
    }

    private void tambahTransaksi() {
        String keterangan = view.getKeteranganInput();
        String nominalTeks = view.getNominalInput();
        String jenis = view.getJenisInput();
        String namaKategoriInput = view.getKategoriInput();

        if (keterangan.isEmpty()) {
            view.tampilkanPeringatan("Validasi Gagal", "Keterangan transaksi wajib diisi.");
            view.fokusKeterangan();
            return;
        }

        if (nominalTeks.isEmpty()) {
            view.tampilkanPeringatan("Validasi Gagal", "Nominal transaksi wajib diisi.");
            view.fokusNominal(false);
            return;
        }

        int nominal;
        try {
            nominal = Integer.parseInt(nominalTeks);
        } catch (NumberFormatException ex) {
            view.tampilkanPeringatan("Validasi Gagal", "Nominal harus berupa angka bulat (contoh: 25000).");
            view.fokusNominal(true);
            return;
        }

        if (nominal <= 0) {
            view.tampilkanPeringatan("Validasi Gagal", "Nominal harus lebih dari 0.");
            view.fokusNominal(true);
            return;
        }

        int saldoSebelum = model.getSaldo();

        if ("Pemasukan".equals(jenis)) {
            model.tambahPemasukan(keterangan, nominal);
        } else {
            if (namaKategoriInput.isEmpty()) {
                view.tampilkanPeringatan("Validasi Gagal", "Kategori wajib diisi untuk transaksi Pengeluaran.");
                view.fokusKategori();
                return;
            }

            Kategori kategori = model.cariKategori(namaKategoriInput);
            if (kategori == null) {
                kategori = new Kategori(namaKategoriInput, "Pengeluaran");
            }
            model.tambahPengeluaran(keterangan, nominal, kategori);
        }

        sinkronkanTampilan();

        if ("Pengeluaran".equals(jenis) && model.getSaldo() == saldoSebelum) {
            view.tampilkanPeringatan(
                    "Transaksi Ditolak",
                    "Saldo tidak mencukupi untuk pengeluaran sebesar Rp " + nominal + "."
            );
            return;
        }

        view.bersihkanForm(false);
        view.setStatusSukses(
                jenis + " berhasil dicatat.",
                "[BERHASIL] " + jenis + ": " + keterangan + " (Rp " + nominal + ")"
        );
    }

    private void simpanData() {
        model.simpanKeFile(FILE_SER);
        view.setStatusSukses("Data tersimpan ke " + FILE_SER, "[INFO] Data disimpan ke " + FILE_SER);
        view.tampilkanInfo("Simpan Berhasil", "Data berhasil disimpan ke '" + FILE_SER + "'.");
    }

    private void muatData() {
        CatatanKeuangan hasilMuat = CatatanKeuangan.muatDariFile(FILE_SER);
        if (hasilMuat != null) {
            this.model = hasilMuat;
            sinkronkanTampilan();
            view.setStatusSukses("Data dimuat ulang dari " + FILE_SER, "[INFO] Data berhasil dimuat dari " + FILE_SER);
            view.tampilkanInfo("Muat Berhasil", "Data berhasil dimuat dari '" + FILE_SER + "'.");
        } else {
            view.tampilkanPeringatan("Gagal Memuat", "File '" + FILE_SER + "' belum tersedia atau gagal dibaca.");
        }
    }

    private void eksporLaporan() {
        model.eksporRekapKeTxt(FILE_TXT);
        view.setStatusSukses("Rekap diekspor ke " + FILE_TXT, "[INFO] Rekap diekspor ke " + FILE_TXT);
        view.tampilkanInfo("Ekspor Berhasil", "Rekap laporan berhasil diekspor ke '" + FILE_TXT + "'.");
    }

    private void sinkronkanTampilan() {
        view.perbaruiTampilan(model.getSaldo(), model.getRiwayat());
    }
}
