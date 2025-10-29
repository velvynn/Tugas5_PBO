package tugasPBO5;

import java.util.Scanner;

public class KomisiSalesman {
    public void hitungKomisi() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan total penjualan: Rp");
        double penjualan = sc.nextDouble();
        double komisi = 0;
        
        if (penjualan <= 2000000) {
            komisi = 100000 + (penjualan * 0.1);
        } else if (penjualan <= 5000000) {
            komisi = 200000 + (penjualan * 0.15);
        } else {
            komisi = 300000 + (penjualan * 0.2);
        }
        
        System.out.println("Komisi yang diterima: Rp" + komisi);
    }
}