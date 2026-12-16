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

public class Petugas implements Serializable {

    private static final long serialVersionUID = 1L;

    // Atribut private (Encapsulation)
    private String namaPetugas;
    private String jabatan;

    // Constructor
    public Petugas(String namaPetugas, String jabatan) {

        if (namaPetugas == null || namaPetugas.isBlank()
                || jabatan == null || jabatan.isBlank()) {

            throw new IllegalArgumentException(
                    "Nama petugas dan jabatan tidak boleh kosong!"
            );
        }

        this.namaPetugas = namaPetugas;
        this.jabatan = jabatan;
    }

    // Getter nama petugas
    public String getNamaPetugas() {
        return namaPetugas;
    }

    // Getter jabatan
    public String getJabatan() {
        return jabatan;
    }

    // Setter nama petugas
    public void setNamaPetugas(String namaPetugas) {
        if (namaPetugas == null || namaPetugas.isBlank()) {
            throw new IllegalArgumentException(
                    "Nama petugas tidak boleh kosong!"
            );
        }

        this.namaPetugas = namaPetugas;
    }

    // Setter jabatan
    public void setJabatan(String jabatan) {
        if (jabatan == null || jabatan.isBlank()) {
            throw new IllegalArgumentException(
                    "Jabatan tidak boleh kosong!"
            );
        }

        this.jabatan = jabatan;
    }

    // Menampilkan data petugas
    public void tampilkanPetugas() {
        System.out.println("Nama Petugas : " + namaPetugas);
        System.out.println("Jabatan      : " + jabatan);
    }
}