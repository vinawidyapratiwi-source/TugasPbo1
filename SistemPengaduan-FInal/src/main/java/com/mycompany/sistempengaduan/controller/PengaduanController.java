
package com.mycompany.sistempengaduan.controller;

import com.mycompany.sistempengaduan.model.Pengaduan;
import com.mycompany.sistempengaduan.model.Petugas;
import com.mycompany.sistempengaduan.repository.PengaduanRepository;
import com.mycompany.sistempengaduan.repository.FileManager;

import java.io.IOException;
import java.util.ArrayList;

public class PengaduanController {

    // MODEL: Menghubungkan Controller dengan pengelolaan data
    private final PengaduanRepository repository;
    private final FileManager fileManager;

    // Constructor
    public PengaduanController() {
        repository = new PengaduanRepository();
        fileManager = new FileManager();
    }

    // CREATE: Menambahkan data pengaduan
    public void tambahPengaduan(
            String nama, String npm, String prodi,
            String fasilitas, String deskripsi,
            String namaPetugas, String jabatan) {

        // Validasi input
        if (namaPetugas == null || namaPetugas.isBlank()
                || jabatan == null || jabatan.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama petugas dan jabatan wajib diisi!"
            );
        }

        Petugas petugas = new Petugas(namaPetugas, jabatan);

        Pengaduan pengaduan = new Pengaduan(
                nama, npm, prodi,
                fasilitas, deskripsi, petugas
        );

        repository.tambahPengaduan(pengaduan);
    }

    // READ: Mengambil seluruh data pengaduan
    public ArrayList<Pengaduan> getDaftarPengaduan() {
        return repository.getDaftarPengaduan();
    }

    // READ: Mencari pengaduan berdasarkan NPM
    public Pengaduan cariPengaduan(String npm) {

        if (npm == null || npm.isBlank()) {
            throw new IllegalArgumentException(
                    "NPM harus diisi!"
            );
        }

        return repository.cariPengaduan(npm);
    }

    // DELETE: Menghapus data pengaduan
    public void hapusPengaduan(String npm) {

        if (npm == null || npm.isBlank()) {
            throw new IllegalArgumentException(
                    "NPM harus diisi!"
            );
        }

        repository.hapusPengaduan(npm);
    }

    // UPDATE: Memproses status pengaduan
    public void prosesPengaduan(String npm) {

        Pengaduan pengaduan = repository.cariPengaduan(npm);

        if (pengaduan == null) {
            throw new IllegalArgumentException(
                    "Data pengaduan tidak ditemukan!"
            );
        }

        pengaduan.prosesPengaduan();
    }

    // Menyimpan data ke file
    public void simpanData() throws IOException {
        fileManager.simpanData(repository.getDaftarPengaduan());
    }

    // Membaca data dari file
    public void muatData()
            throws IOException, ClassNotFoundException {

        if (!fileManager.fileTersedia()) {
            return;
        }

        ArrayList<Pengaduan> data = fileManager.bacaData();
        repository.setDaftarPengaduan(data);
    }
}
