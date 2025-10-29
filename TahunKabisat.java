package tugasPBO5;

import java.util.Scanner;

public class TahunKabisat {
    public void cekTahunKabisat() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan tahun: ");
        int tahun = sc.nextInt();
        
        if ((tahun % 4 == 0 && tahun % 100 != 0) || (tahun % 400 == 0)) {
            System.out.println(tahun + " adalah tahun kabisat.");
        } else {
            System.out.println(tahun + " bukan tahun kabisat.");
        }
    }
}