package com.mycompany.sistempengaduan.repository;

import com.mycompany.sistempengaduan.model.Pengaduan;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class FileManager {

    private static final String NAMA_FILE = "data_pengaduan.ser";

    // Menyimpan data pengaduan ke file
    public void simpanData(ArrayList<Pengaduan> daftarPengaduan)
            throws IOException {

        ArrayList<Pengaduan> dataUntukDisimpan =
                (daftarPengaduan != null) ? daftarPengaduan : new ArrayList<>();

        try (FileOutputStream fileOut =
                     new FileOutputStream(NAMA_FILE);
             ObjectOutputStream objectOut =
                     new ObjectOutputStream(fileOut)) {

            objectOut.writeObject(dataUntukDisimpan);
            objectOut.flush();

            System.out.println("Data berhasil disimpan.");
        }
    }

    // Membaca data pengaduan dari file
    public ArrayList<Pengaduan> bacaData()
            throws IOException, ClassNotFoundException {

        File file = new File(NAMA_FILE);
        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (FileInputStream fileIn =
                     new FileInputStream(file);
             ObjectInputStream objectIn =
                     new ObjectInputStream(fileIn)) {

            Object obj = objectIn.readObject();

            if (obj instanceof ArrayList<?> rawList) {
                ArrayList<Pengaduan> hasil = new ArrayList<>();
                for (Object item : rawList) {
                    if (item instanceof Pengaduan pengaduan) {
                        hasil.add(pengaduan);
                    }
                }
                System.out.println("Data berhasil dibaca.");
                return hasil;
            }
        }

        // Tutup stream dulu baru hapus file lama, lalu mulai dengan list kosong
        System.out.println("Format data_pengaduan.ser lama tidak cocok, mereset file...");
        if (file.delete()) {
            System.out.println("File lama berhasil dihapus.");
        }
        return new ArrayList<>();
    }

    // Mengecek apakah file tersedia
    public boolean fileTersedia() {
        return new File(NAMA_FILE).exists();
    }
}