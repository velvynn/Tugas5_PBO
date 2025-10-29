package tugasPBO5;

import java.util.Scanner;

public class GajiKaryawan {
    public void hitungGaji() {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Masukkan NIK: ");
        String nik = sc.next();
        System.out.print("Masukkan nama: ");
        String nama = sc.next();
        System.out.print("Masukkan kode golongan (1-4): ");
        int golongan = sc.nextInt();
        System.out.print("Status pernikahan (Menikah/Belum menikah/Cerai): ");
        String status = sc.next();
        System.out.print("Jumlah anak: ");
        int anak = sc.nextInt();
        
        int gajiPokok = 0;
        double tunjanganPasangan = 0, tunjanganAnak = 0;
        
        switch (golongan) {
            case 1: gajiPokok = 1200000; break;
            case 2: gajiPokok = 1500000; break;
            case 3: gajiPokok = 1750000; break;
            case 4: gajiPokok = 2000000; break;
            default: System.out.println("Golongan tidak valid");
        }
        
        if (status.equalsIgnoreCase("Menikah")) {
            tunjanganPasangan = gajiPokok * 0.1;
        }
        
        if (anak > 0) {
            tunjanganAnak = gajiPokok * 0.05 * anak;
        }
        
        double gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;
        System.out.println("Gaji bersih: Rp" + gajiBersih);
    }
}