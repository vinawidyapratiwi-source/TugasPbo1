
package com.mycompany.sistempengaduan.model;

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

        // Validasi input
        if (nama == null || nama.isBlank()
                || npm == null || npm.isBlank()
                || prodi == null || prodi.isBlank()
                || fasilitas == null || fasilitas.isBlank()
                || deskripsi == null || deskripsi.isBlank()) {

            throw new IllegalArgumentException(
                    "Semua data pengaduan wajib diisi!"
            );
        }

        // Validasi NPM
        if (!npm.matches("[0-9]{10}")) {
            throw new IllegalArgumentException(
                    "NPM harus terdiri dari 10 digit angka!"
            );
        }

        if (petugas == null) {
            throw new IllegalArgumentException(
                    "Data petugas tidak boleh kosong!"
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
        if (petugas == null) {
            throw new IllegalArgumentException(
                    "Petugas tidak boleh kosong!"
            );
        }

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
        setStatus("Diproses");
        System.out.println("Pengaduan sedang diproses.");
    }

    // Mengubah status pengaduan menjadi selesai
    public void selesaikanPengaduan() {
        setStatus("Selesai");
        System.out.println("Pengaduan berhasil diselesaikan.");
    }
}
