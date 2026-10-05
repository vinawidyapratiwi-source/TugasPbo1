/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */
public class Pengaduan extends DataPelapor implements TindakLanjut {

    private String fasilitas;
    private String deskripsi;
    private String status;

    public Pengaduan(String nama, String npm, String prodi,
                     String fasilitas, String deskripsi) {

        super(nama, npm, prodi);

        this.fasilitas = fasilitas;
        this.deskripsi = deskripsi;
        this.status = "Menunggu";
    }

    // Polymorphism / Override dari abstract class
    @Override
    public void tampilkanData() {

        System.out.println("=== DATA PENGADUAN ===");
        System.out.println("Nama      : " + nama);
        System.out.println("NPM       : " + npm);
        System.out.println("Prodi     : " + prodi);
        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);
    }

    // Implementasi dari interface TindakLanjut
    @Override
    public void prosesPengaduan() {

        status = "Sedang Diproses";
        System.out.println("Pengaduan sedang diproses.");
    }
}