/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengaduan.repository;

import com.mycompany.sistempengaduan.model.Pengaduan;
import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author Hype AMD
 */
public class PengaduanRepository {
    // ArrayList untuk menyimpan seluruh data pengaduan
    private ArrayList<Pengaduan> daftarPengaduan;

    // HashMap untuk mencari pengaduan berdasarkan NPM
    private HashMap<String, Pengaduan> dataPengaduan;

    public PengaduanRepository() {
        daftarPengaduan = new ArrayList<>();
        dataPengaduan = new HashMap<>();
    }

    // Menambahkan data pengaduan
    public void tambahPengaduan(Pengaduan pengaduan) {
        if (pengaduan == null) {
            throw new IllegalArgumentException(
                "Data pengaduan tidak boleh kosong."
            );
        }

        String npm = pengaduan.getNpm();

        if (dataPengaduan.containsKey(npm)) {
            throw new IllegalArgumentException(
                "NPM tersebut sudah memiliki pengaduan."
            );
        }

        daftarPengaduan.add(pengaduan);
        dataPengaduan.put(npm, pengaduan);
    }

    // Mengambil seluruh data pengaduan
    public ArrayList<Pengaduan> getDaftarPengaduan() {
        return new ArrayList<>(daftarPengaduan);
    }

    // Mencari data berdasarkan NPM
    public Pengaduan cariPengaduan(String npm) {
        return dataPengaduan.get(npm);
    }

    // Menghapus data berdasarkan NPM
    public void hapusPengaduan(String npm) {
        Pengaduan pengaduan = dataPengaduan.remove(npm);

        if (pengaduan != null) {
            daftarPengaduan.remove(pengaduan);
        }
    }

    // Mengganti seluruh data setelah membaca file
    public void setDaftarPengaduan(
            ArrayList<Pengaduan> daftarBaru) {

        daftarPengaduan.clear();
        dataPengaduan.clear();

        for (Pengaduan pengaduan : daftarBaru) {
            tambahPengaduan(pengaduan);
        }
    }
    
}
