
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

        try (FileOutputStream fileOut =
                     new FileOutputStream(NAMA_FILE);
             ObjectOutputStream objectOut =
                     new ObjectOutputStream(fileOut)) {

            objectOut.writeObject(daftarPengaduan);
            objectOut.flush();

            System.out.println("Data berhasil disimpan.");
        }
    }

    // Membaca data pengaduan dari file
    @SuppressWarnings("unchecked")
    public ArrayList<Pengaduan> bacaData()
            throws IOException, ClassNotFoundException {

        try (FileInputStream fileIn =
                     new FileInputStream(NAMA_FILE);
             ObjectInputStream objectIn =
                     new ObjectInputStream(fileIn)) {

            ArrayList<Pengaduan> data =
                    (ArrayList<Pengaduan>) objectIn.readObject();

            System.out.println("Data berhasil dibaca.");

            return data;
        }
    }

    // Mengecek apakah file tersedia
    public boolean fileTersedia() {
        return new File(NAMA_FILE).exists();
    }
}
