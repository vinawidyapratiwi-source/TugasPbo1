
package com.mycompany.sistempengaduan.controller;

import com.mycompany.sistempengaduan.model.Pengaduan;
import com.mycompany.sistempengaduan.model.Petugas;
import com.mycompany.sistempengaduan.repository.PengaduanRepository;
import com.mycompany.sistempengaduan.repository.FileManager;

import java.io.IOException;
import java.util.ArrayList;

public class PengaduanController {

    private PengaduanRepository repository;
    private FileManager fileManager;

    public PengaduanController() {
        repository = new PengaduanRepository();
        fileManager = new FileManager();
    }

    public void tambahPengaduan(
            String nama, String npm, String prodi,
            String fasilitas, String deskripsi,
            String namaPetugas, String jabatan) {

        Petugas petugas = new Petugas(namaPetugas, jabatan);

        Pengaduan pengaduan = new Pengaduan(
                nama, npm, prodi,
                fasilitas, deskripsi, petugas
        );

        repository.tambahPengaduan(pengaduan);
    }

    public ArrayList<Pengaduan> getDaftarPengaduan() {
        return repository.getDaftarPengaduan();
    }

    public Pengaduan cariPengaduan(String npm) {
        return repository.cariPengaduan(npm);
    }

    public void hapusPengaduan(String npm) {
        repository.hapusPengaduan(npm);
    }

    public void prosesPengaduan(String npm) {
        Pengaduan pengaduan = repository.cariPengaduan(npm);

        if (pengaduan == null) {
            throw new IllegalArgumentException(
                    "Data pengaduan tidak ditemukan!"
            );
        }

        pengaduan.prosesPengaduan();
    }

    public void simpanData() throws IOException {
        fileManager.simpanData(repository.getDaftarPengaduan());
    }

    public void muatData()
            throws IOException, ClassNotFoundException {

        if (!fileManager.fileTersedia()) {
            return;
        }

        ArrayList<Pengaduan> data = fileManager.bacaData();
        repository.setDaftarPengaduan(data);
    }
}
