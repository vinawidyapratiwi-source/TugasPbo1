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

    // Relasi antar-objek
    private Petugas petugas;

    public Pengaduan(String nama, String npm, String prodi,
                     String fasilitas, String deskripsi,
                     Petugas petugas) {

        super(nama, npm, prodi);

        if (nama == null || nama.isBlank()
                || npm == null || npm.isBlank()
                || fasilitas == null || fasilitas.isBlank()
                || deskripsi == null || deskripsi.isBlank()) {
            throw new IllegalArgumentException(
                "Data pengaduan tidak boleh kosong!"
            );
        }

        this.fasilitas = fasilitas;
        this.deskripsi = deskripsi;
        this.status = "Menunggu";
        this.petugas = petugas;
    }

    @Override
    public void tampilkanData() {
        System.out.println("=== DATA PENGADUAN ===");
        System.out.println("Nama      : " + nama);
        System.out.println("NPM       : " + npm);
        System.out.println("Prodi     : " + prodi);
        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);

        System.out.println("\n=== DATA PETUGAS ===");

        if (petugas != null) {
            petugas.tampilkanPetugas();
        } else {
            System.out.println("Belum ada petugas.");
        }
    }

    @Override
    public void prosesPengaduan() {
        status = "Sedang Diproses";
        System.out.println("Pengaduan sedang diproses.");
    }
}