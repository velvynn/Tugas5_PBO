package tugasPBO5;

import java.util.Scanner;

public class LuasBangunDatar {
    public void hitungLuas() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pilih jenis bangun datar:");
        System.out.println("1. Persegi\n2. Segitiga\n3. Lingkaran\n4. Trapesium\n5. Layang-layang");
        System.out.print("Pilih (1-5): ");
        int pilihan = sc.nextInt();
        
        double luas = 0;
        
        switch(pilihan) {
            case 1:
                System.out.print("Masukkan sisi persegi: ");
                double sisi = sc.nextDouble();
                luas = sisi * sisi;
                break;
            case 2:
                System.out.print("Masukkan alas segitiga: ");
                double alas = sc.nextDouble();
                System.out.print("Masukkan tinggi segitiga: ");
                double tinggi = sc.nextDouble();
                luas = 0.5 * alas * tinggi;
                break;
            case 3:
                System.out.print("Masukkan jari-jari lingkaran: ");
                double jariJari = sc.nextDouble();
                luas = Math.PI * jariJari * jariJari;
                break;
            case 4:
                System.out.print("Masukkan panjang sisi atas trapesium: ");
                double atas = sc.nextDouble();
                System.out.print("Masukkan panjang sisi bawah trapesium: ");
                double bawah = sc.nextDouble();
                System.out.print("Masukkan tinggi trapesium: ");
                double tinggiTrapesium = sc.nextDouble();
                luas = 0.5 * (atas + bawah) * tinggiTrapesium;
                break;
            case 5:
                System.out.print("Masukkan diagonal pertama: ");
                double d1 = sc.nextDouble();
                System.out.print("Masukkan diagonal kedua: ");
                double d2 = sc.nextDouble();
                luas = 0.5 * d1 * d2;
                break;
            default:
                System.out.println("Pilihan tidak valid");
        }
        
        System.out.println("Luas bangun datar: " + luas);
    }
}