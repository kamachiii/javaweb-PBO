/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;

/**
 *
 * @author hengk
 */
public class Produk implements Serializable {
    private int id, jenisId, stok;
    private String kode, nama, kondisi, keterangan, foto;
    private double harga;
    
    private Jenis jenis;

    public Produk() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getJenisId() {
        return jenisId;
    }

    public void setJenisId(int jenisId) {
        this.jenisId = jenisId;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public String getKode() {
        return kode;
    }

    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKondisi() {
        return kondisi;
    }

    public void setKondisi(String kondisi) {
        this.kondisi = kondisi;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public void setKeterangan(String keterangan) {
        this.keterangan = keterangan;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public Jenis getJenis() {
        return jenis;
    }

    public void setJenis(Jenis jenis) {
        this.jenis = jenis;
    }

    @Override
    public String toString() {
        return "Produk{" + "id=" + id + ", jenisId=" + jenisId + ", stok=" + stok + ", kode=" + kode + ", nama=" + nama + ", kondisi=" + kondisi + ", keterangan=" + keterangan + ", foto=" + foto + ", harga=" + harga + ", jenis=" + jenis + '}';
    }
}
