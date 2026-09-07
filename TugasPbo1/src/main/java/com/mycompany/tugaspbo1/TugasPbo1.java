/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */

class Pengaduan {
    String namaPelapor;
    String npm;
    String prodi;
    String fasilitas;
    String deskripsi;
    String status;

    Pengaduan(String namaPelapor,String npm,String prodi, String fasilitas, String deskripsi) {
        this.namaPelapor = namaPelapor;
        this.npm = npm;
        this.prodi = prodi;
        this.fasilitas = fasilitas;
        this.deskripsi = deskripsi;
        this.status = "Menunggu";
    }

    void tampilkanPengaduan() {
        System.out.println("Nama      : " + namaPelapor);
        System.out.println("Npm       : " + npm);
        System.out.println("Prodi     : " + prodi);
        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);
    }
}

public class TugasPbo1 {

    public static void main(String[] args) {
        Pengaduan pengaduan1 = new Pengaduan (
            "Vina Widya pratiwi",
            "2557071006",
            "Manajemen Informatika",
            "AC Kelas Mipa T A",
            "AC tidak menyala"
        );

        pengaduan1.tampilkanPengaduan();
    }
}