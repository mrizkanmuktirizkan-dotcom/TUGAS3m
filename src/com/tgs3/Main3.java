package com.tgs3;

import java.util.Scanner;
import java.util.Locale;
import java.text.NumberFormat;

public class Main3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale indonesia =new Locale("id", "ID");
        NumberFormat rupiah = NumberFormat.getCurrencyInstance(indonesia);

        double[] gaji = {5000000, 6500000, 9500000};
        double[] lembur = {0.30, 0.32, 0.35};

    System.out.println("Masukkan Golongan (A/B/C): ");
    char Golongan = input.next().charAt(0);

        double gajipokok = 0;

    boolean golonganValid=true;
    if (Golongan == 'A') {
        gajipokok = gaji[0];
    } else if (Golongan == 'B') {
        gajipokok = gaji[1];
    } else if (Golongan ==  'C') {
        gajipokok = gaji[2];
    } else {
        golonganValid=false;
        System.out.println("Glongan tidak valid");
        }
    if (golonganValid){
        System.out.println("Masukkan Jumlah Lembur; ");
        int jamlembur = input.nextInt();

    double gajilembur = 0;

    if (jamlembur == 0){
        gajilembur = gajipokok * 0;
    } else if (jamlembur > 0 && jamlembur <= 5){
        gajilembur = gajipokok * lembur[jamlembur - 1];
    } else if (jamlembur >5){
        gajilembur = gajipokok * lembur[4];
    } else if (jamlembur <0){
        System.out.println("Jam lembur tidak valid");
    }
    double totalgaji = gajipokok + gajilembur;
    System.out.println("Total Gaji Karyawan:" +rupiah.format(totalgaji));
}
    input.close();
    }
}










                


    
    

