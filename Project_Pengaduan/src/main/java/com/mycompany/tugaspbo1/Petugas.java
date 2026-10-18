/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */
public class Petugas {
    
    private String namaPetugas;
    private String jabatan;

    public Petugas(String namaPetugas, String jabatan) {
        this.namaPetugas = namaPetugas;
        this.jabatan = jabatan;
    }

    public String getNamaPetugas() {
        return namaPetugas;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void tampilkanPetugas() {
        System.out.println("Nama Petugas : " + namaPetugas);
        System.out.println("Jabatan      : " + jabatan);
    } 
}
