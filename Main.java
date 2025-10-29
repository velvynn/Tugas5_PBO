package tugasPBO5;

public class Main {
    public static void main(String[] args) {
        // manggil class
        BilanganGenapGanjil genapGanjil = new BilanganGenapGanjil();
        genapGanjil.cekGenapGanjil();
        
        KodeHari kodeHari = new KodeHari();
        kodeHari.tampilkanHari();
        
        GajiKaryawan gajiKaryawan = new GajiKaryawan();
        gajiKaryawan.hitungGaji();
        
        TahunKabisat tahunKabisat = new TahunKabisat();
        tahunKabisat.cekTahunKabisat();
        
        KomisiSalesman komisiSalesman = new KomisiSalesman();
        komisiSalesman.hitungKomisi();
        
        KasirSederhana kasir = new KasirSederhana();
        kasir.hitungTotalBelanja();
        
        LuasBangunDatar luasBangunDatar = new LuasBangunDatar();
        luasBangunDatar.hitungLuas();
    }
}