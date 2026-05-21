/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class Karyawan {
    // encapsulation
    private int idKaryawan;
    private String namaKaryawan;
    private  String asalDivisi;
    private double target;
    private double kedisiplinan;
    private double inovasi;
    private double nilaiAkhir;
    private String status;
    
    // constructor kosong
    public Karyawan(){
        
    }
    // constructor untuk input data, id nya kan auto increment, jd ga input id
    public Karyawan(String namaKayawan, String asalDivisi, double target, double kedisiplinan, double inovasi, double nilaiAkhir , String status) {
        this.namaKaryawan = namaKaryawan;
        this.asalDivisi = asalDivisi;
        this.target = target;
        this.kedisiplinan = kedisiplinan;
        this.inovasi = inovasi;
        this.nilaiAkhir = hitungNilaiAkhir();
        this.status = status;
        
    }
    // constructor buat read 
    public Karyawan(int idKaryawan, String namaKayawan, String asalDivisi, double target, double kedisiplinan, double inovasi, double nilaiAkhir, String status) {
        this.idKaryawan = idKaryawan;
        this.namaKaryawan = namaKaryawan;
        this.asalDivisi = asalDivisi;
        this.target = target;
        this.kedisiplinan = kedisiplinan;
        this.inovasi = inovasi;
        this.nilaiAkhir = hitungNilaiAkhir();
        this.status = status;
        
    }
    
    // hitung nilai akhir 
    public double hitungNilaiAkhir(){
        return (this.target + this.inovasi + this.kedisiplinan) / 3.0;
    }
    public int getIdKaryawan() {return idKaryawan;}
    public void setId(int aInt) {
        this.idKaryawan = idKaryawan;
    }
    public String getnamaKaryawan() {return namaKaryawan;}
    public void setNama(String string) {
        this.namaKaryawan = namaKaryawan;
    }
    public String getAsalDivisi() {return asalDivisi;}
    public void setAsal(String string) {
        this.asalDivisi = asalDivisi;
    }
    public double getTarget() {return target;}
    public void setTarget(double aDouble) {
        this.target = target;
        this.nilaiAkhir = hitungNilaiAkhir();
    }
    public double getKedisiplinan() {return kedisiplinan;}
    public void setKedisiplinan(double aDouble) {
        this.kedisiplinan = kedisiplinan;
        this.nilaiAkhir = hitungNilaiAkhir();
    }
    public double getInovasi() {return inovasi;}
    public void setInovasi(double aDouble) {
        this.inovasi = inovasi;
        this.nilaiAkhir = hitungNilaiAkhir();
    }
    public double getNilaiAkhir() {return nilaiAkhir;}
    public void setNilaiAkhir(double aDouble) {
        this.nilaiAkhir = nilaiAkhir;
    }
    public String getStatus() {return status;}
    public void setStatus(String string) {
        this.status = status;
    }
    
    
    
    
}
