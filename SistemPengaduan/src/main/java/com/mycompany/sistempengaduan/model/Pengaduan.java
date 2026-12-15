/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengaduan.model;

/**
 *
 * @author Hype AMD
 */
public class Pengaduan extends DataPelapor implements TindakLanjut {

    private String fasilitas;
    private String deskripsi;
    private String status;
    private Petugas petugas;

    // Constructor
    public Pengaduan(String nama, String npm, String prodi,
                     String fasilitas, String deskripsi,
                     Petugas petugas) {

        super(nama, npm, prodi);

        if (nama == null || nama.isBlank()
                || npm == null || npm.isBlank()
                || prodi == null || prodi.isBlank()
                || fasilitas == null || fasilitas.isBlank()
                || deskripsi == null || deskripsi.isBlank()) {

            throw new IllegalArgumentException(
                    "Data pengaduan tidak boleh kosong!"
            );
        }

        this.fasilitas = fasilitas;
        this.deskripsi = deskripsi;
        this.petugas = petugas;
        this.status = "Menunggu";
    }

    // Getter
    public String getFasilitas() {
        return fasilitas;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getStatus() {
        return status;
    }

    public Petugas getPetugas() {
        return petugas;
    }
    
 // Setter
    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException(
                    "Status tidak boleh kosong!"
            );
        }

        this.status = status;
    }

    public void setPetugas(Petugas petugas) {
        this.petugas = petugas;
    }

    // Menampilkan seluruh data pengaduan
    @Override
    public void tampilkanData() {

        System.out.println("===== DATA PENGADUAN =====");

        tampilkanDataPelapor();

        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);

        System.out.println("\n===== DATA PETUGAS =====");

        if (petugas != null) {
            petugas.tampilkanPetugas();
        } else {
            System.out.println("Belum ada petugas.");
        }
    }

    // Implementasi interface TindakLanjut
    @Override
    public void prosesPengaduan() {
        status = "Diproses";
        System.out.println("Pengaduan sedang diproses.");
    }
    
    
}
    
