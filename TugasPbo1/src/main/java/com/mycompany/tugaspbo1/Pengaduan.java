/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo1;

/**
 *
 * @author Hype AMD
 */
public class Pengaduan {
    private String namaPelapor;
    private String npm;
    private String prodi;
    private String fasilitas;
    private String deskripsi;
    private String status;

    public Pengaduan(String namaPelapor, String npm, String prodi,String fasilitas, String deskripsi) {

        this.namaPelapor = namaPelapor;
        this.npm = npm;
        this.prodi = prodi;
        this.fasilitas = fasilitas;
        this.deskripsi = deskripsi;
        this.status = "Menunggu";
    }
    
    public String getnamaPelapor(){
        return namaPelapor;
    }
    
    public void setnamaPelapor(){
        this.namaPelapor = namaPelapor;
    }
    
    public String getnpm(){
        return npm;
    }
    
    public void setnpm(){
        this.npm = npm;
    }
    
    public String getprodi(){
        return prodi;
    }
    
    public void setprodi(){
        this.prodi = prodi;
    }
    
    public String getfasilitas(){
        return fasilitas;
    }
    
    public void setfasilitas(){
        this.fasilitas = fasilitas;
    }
    
    public String getdeskripsi(){
        return deskripsi;
    }
    
    public void setdeskripsi(){
        this.deskripsi = deskripsi;
    }
    
    public String getstatus(){
        return status;
    }
    
    public void setstatus(){
        this.status = status;
    }
    
    public void tampilkanPengaduan() {
        System.out.println("===== DATA PENGADUAN =====");
        System.out.println("Nama      : " + namaPelapor);
        System.out.println("NPM       : " + npm);
        System.out.println("Prodi     : " + prodi);
        System.out.println("Fasilitas : " + fasilitas);
        System.out.println("Deskripsi : " + deskripsi);
        System.out.println("Status    : " + status);
    }
}
