package com.mycompany.mahasiswa;

public class Main {

    public static void main(String[] args) {

        System.out.println("############################################");
        System.out.println("#        PROGRAM JAVA OOP - MAHASISWA      #");
        System.out.println("############################################\n");

        // ===== OBJECT DARI CONSTRUCTOR 1 (tanpa parameter) =====
        System.out.println(">>> Object dari Constructor 1 (Default) <<<\n");
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.tampilkanData();
        mhs1.sapa();
        System.out.println(mhs1.getIdentitas());
        System.out.println(mhs1.getStatusKelulusan());
        mhs1.setIpk(3.00);
        System.out.println("IPK sekarang: " + mhs1.getIpk());

        System.out.println();

        // ===== OBJECT DARI CONSTRUCTOR 2 (dengan parameter) =====
        System.out.println(">>> Object dari Constructor 2 (Berparameter) <<<\n");
        Mahasiswa mhs2 = new Mahasiswa("Desy Auliani", "2410010416", "Teknik Informatika", 3.87);

        mhs2.tampilkanData();
        mhs2.sapa();
        System.out.println(mhs2.getIdentitas());
        System.out.println(mhs2.getStatusKelulusan());
        System.out.println("Jurusan  : " + mhs2.getJurusan());
        mhs2.setIpk(5.0);

        System.out.println();
        System.out.println("############################################");
        System.out.println("#              PROGRAM SELESAI             #");
        System.out.println("############################################");
    }
}