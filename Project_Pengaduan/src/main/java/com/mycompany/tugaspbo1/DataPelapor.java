/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */
public abstract class DataPelapor {

    protected String nama;
    protected String npm;
    protected String prodi;

    public DataPelapor(String nama, String npm, String prodi) {
        this.nama = nama;
        this.npm = npm;
        this.prodi = prodi;
    }

    // Abstract method
    public abstract void tampilkanData();
}