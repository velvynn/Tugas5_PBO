package tugasPBO5;

import java.util.Scanner;

public class KasirSederhana {
    public void hitungTotalBelanja() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Apakah Anda memiliki kartu member? (ya/tidak): ");
        String member = sc.next();
        System.out.print("Masukkan total belanja: Rp");
        double belanja = sc.nextDouble();
        double diskon = 0;
        
        if (member.equalsIgnoreCase("ya")) {
            if (belanja > 500000) {
                diskon = 50000;
            } else if (belanja > 100000) {
                diskon = 15000;
            }
        } else {
            if (belanja > 100000) {
                diskon = 10000;
            }
        }
        
        double totalBayar = belanja - diskon;
        System.out.println("Total yang harus dibayar: Rp" + totalBayar);
    }
}