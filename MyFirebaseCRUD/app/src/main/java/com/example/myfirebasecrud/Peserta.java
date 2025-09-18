package com.example.myfirebasecrud;

import java.io.Serializable;

public class Peserta implements Serializable
{
    private String nim;
    private String nama;
    private String prodi;
    private String email;
    private String key;

    public Peserta()
    {
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProdi() {
        return prodi;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String toString()
    {
        return " "+nim+"" +
                "" +nama+"" +
                "" +prodi+"" +
                "" +email;
    }
    public Peserta(String nm, String nma, String pr, String em)
    {
        email=em;
        nama=nma;
        prodi=pr;
        nim=nm;
    }
}


