/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mahasiswa;

/**
 *
 * @author USER
 */
public class Mahasiswa {

    private String nama;
    private String npm;
    private String jurusan;
    private double ipk;

    public Mahasiswa() {
        this.nama    = "Tidak Diketahui";
        this.npm     = "000000";
        this.jurusan = "Umum";
        this.ipk     = 0.0;
    }

    public Mahasiswa(String nama, String npm, String jurusan, double ipk) {
        this.nama    = nama;
        this.npm     = npm;
        this.jurusan = jurusan;
        this.ipk     = ipk;
    }

    public String getIdentitas() {
        return "Nama: " + nama + " | NPM: " + npm;
    }

    public String getStatusKelulusan() {
        if (ipk >= 3.5) {
            return nama + " lulus dengan predikat CUMLAUDE";
        } else if (ipk >= 2.0) {
            return nama + " lulus dengan predikat MEMUASKAN";
        } else {
            return nama + " belum memenuhi syarat kelulusan";
        }
    }

    public double getIpk() {
        return ipk;
    }

    public String getNama() {
        return nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void tampilkanData() {
        System.out.println("==============================");
        System.out.println("  DATA MAHASISWA");
        System.out.println("==============================");
        System.out.println("Nama    : " + nama);
        System.out.println("NPM     : " + npm);
        System.out.println("Jurusan : " + jurusan);
        System.out.println("IPK     : " + ipk);
        System.out.println("==============================");
    }

    public void setIpk(double ipk) {
        if (ipk >= 0.0 && ipk <= 4.0) {
            this.ipk = ipk;
            System.out.println("IPK berhasil diperbarui menjadi: " + ipk);
        } else {
            System.out.println("IPK tidak valid! Harus antara 0.0 - 4.0");
        }
    }

    public void sapa() {
        System.out.println("Halo, " + nama + "! Selamat datang di sistem akademik.");
    }
}
