package com.example.inventarisbarang;

public class Barang {
    private String barangID; // Properti barangID
    private String namaBarang;
    private int jumlahBarang;
    private String lokasiSimpan;

    // Konstruktor kosong diperlukan untuk Firebase
    public Barang() {
    }

    // Konstruktor dengan barangID
    public Barang(String barangID, String namaBarang, int jumlahBarang, String lokasiSimpan) {
        this.barangID = barangID;
        this.namaBarang = namaBarang;
        this.jumlahBarang = jumlahBarang;
        this.lokasiSimpan = lokasiSimpan;
    }

    // Getter untuk barangID
    public String getBarangID() {
        return barangID;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public int getJumlahBarang() {
        return jumlahBarang;
    }

    public String getLokasiSimpan() {
        return lokasiSimpan;
    }

    public void setBarangID(String barangID) {
        this.barangID = barangID;
    }
}


