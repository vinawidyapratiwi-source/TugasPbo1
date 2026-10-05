 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */
public class TugasPbo1 {

  public static void main(String[] args) {

        Pengaduan pengaduan1 = new Pengaduan(
            "Vina Widya Pratiwi",
            "2557071006",
            "Ilmu Komputer",
            "AC Kelas MIPA T A",
            "AC tidak menyala"
        );

        // Polymorphism
        DataPelapor data = pengaduan1;

        data.tampilkanData();

        System.out.println();

        // Interface
        TindakLanjut tindak = pengaduan1;

        tindak.prosesPengaduan();

        System.out.println();

        // Menampilkan data setelah diproses
        data.tampilkanData();
    }
}