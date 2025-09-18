package com.example.utspbm;

public class Barang {
    private String id; // ID barang
    private String namaBarang;
    private int jumlahBarang;
    private String lokasiSimpan;

    // Constructor kosong
    public Barang() {
    }

    // Constructor dengan parameter
    public Barang(String id, String namaBarang, int jumlahBarang, String lokasiSimpan) {
        this.id = id;
        this.namaBarang = namaBarang;
        this.jumlahBarang = jumlahBarang;
        this.lokasiSimpan = lokasiSimpan;
    }

    // Getter dan Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }

    public void setJumlahBarang(int jumlahBarang) {
        this.jumlahBarang = jumlahBarang;
    }

    public String getLokasiSimpan() {
        return lokasiSimpan;
    }

    public void setLokasiSimpan(String lokasiSimpan) {
        this.lokasiSimpan = lokasiSimpan;
    }
}