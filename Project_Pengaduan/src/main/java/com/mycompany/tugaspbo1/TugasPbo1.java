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

       try {
            Petugas petugas1 = new Petugas(
                "Andi Saputra",
                "Staf Sarana dan Prasarana"
            );

            Pengaduan pengaduan1 = new Pengaduan(
                "Vina Widya Pratiwi",
                "2557071006",
                "Ilmu Komputer",
                "AC Kelas MIPA T A",
                "AC tidak menyala",
                petugas1
            );

            DataPelapor data = pengaduan1;
            data.tampilkanData();

            System.out.println();

            TindakLanjut tindak = pengaduan1;
            tindak.prosesPengaduan();

            System.out.println("\n=== DATA SETELAH DIPROSES ===");
            data.tampilkanData();

        } catch (IllegalArgumentException e) {

            System.out.println("Terjadi kesalahan: " + e.getMessage());

        } catch (Exception e) {

            System.out.println("Terjadi error: " + e.getMessage());

        } finally {

            System.out.println("\nProgram selesai dijalankan.");
        }
  }
}