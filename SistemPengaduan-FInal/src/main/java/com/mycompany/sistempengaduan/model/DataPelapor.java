/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistempengaduan.model;

/**
 *
 * @author Hype AMD
 */
import java.io.Serializable;

public abstract class DataPelapor implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String nama;
    protected String npm;
    protected String prodi;

    // Constructor
    public DataPelapor(String nama, String npm, String prodi) {
        this.nama = nama;
        this.npm = npm;
        this.prodi = prodi;
    }

    // Menampilkan data pelapor
    public void tampilkanDataPelapor() {
        System.out.println("Nama  : " + nama);
        System.out.println("NPM   : " + npm);
        System.out.println("Prodi : " + prodi);
    }

    // Getter untuk mengambil NPM
    public String getNpm() {
        return npm;
    }

    // Getter untuk mengambil nama
    public String getNama() {
        return nama;
    }

    // Getter untuk mengambil prodi
    public String getProdi() {
        return prodi;
    }

    // Abstract method
    public abstract void tampilkanData();
}