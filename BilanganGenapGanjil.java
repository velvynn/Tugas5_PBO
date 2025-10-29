package tugasPBO5;

import java.util.Scanner;

public class BilanganGenapGanjil {
    public void cekGenapGanjil() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan sebuah bilangan: ");
        int bilangan = sc.nextInt();
        
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan genap.");
        } else {
            System.out.println(bilangan + " adalah bilangan ganjil.");
        }
    }
}