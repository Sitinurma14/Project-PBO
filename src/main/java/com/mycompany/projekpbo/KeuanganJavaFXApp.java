package com.mycompany.projekpbo;

import javafx.application.Application;
import javafx.stage.Stage;

public class KeuanganJavaFXApp extends Application {

    private static final String FILE_SER = "catatan_keuangan.ser";

    @Override
    public void start(Stage primaryStage) {
        CatatanKeuangan dimuat = CatatanKeuangan.muatDariFile(FILE_SER);
        CatatanKeuangan model = (dimuat != null)
                ? dimuat
                : new CatatanKeuangan("Siti Nurmawati", "Mahasiswa D3 Manajemen Informatika");

        KeuanganView view = new KeuanganView(primaryStage);
        new KeuanganController(model, view);

        view.tampilkan();
    }

    public static void main(String[] args) {
        launch(args);
    }
}