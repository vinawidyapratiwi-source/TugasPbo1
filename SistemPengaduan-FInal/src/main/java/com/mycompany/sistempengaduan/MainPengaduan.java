/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengaduan;

/**
 *
 * @author Hype AMD
 */
import com.mycompany.sistempengaduan.controller.PengaduanController;
import com.mycompany.sistempengaduan.view.HalamanPengaduan;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MainPengaduan extends Application {

    @Override
    public void start(Stage stage) {

        PengaduanController controller =
                new PengaduanController();

        HalamanPengaduan halaman =
                new HalamanPengaduan(controller);

        Scene scene = new Scene(halaman, 1100, 750);

        stage.setTitle("Sistem Pengaduan Fasilitas");
        stage.setScene(scene);
        stage.setMinWidth(900);
        stage.setMinHeight(650);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}