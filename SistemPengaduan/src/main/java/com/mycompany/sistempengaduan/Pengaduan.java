/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengaduan;

/**
 *
 * @author Hype AMD
 */
package com.mycompany.tugaspbo1;

public class Pengaduan extends DataPelapor {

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

    public void tampilkanPengaduan() {
        System.out.println("=== DATA PENGADUAN ===");
        System.out.println("Nama      : " + nama);
        System.out.println("NPM       : " + npm);
        System.out.println("Prodi     : " + prodi);
        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);
    }
}
