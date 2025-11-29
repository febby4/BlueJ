public class KendaraanP1_Method{
    public static void main (String [] args){
        KendaraanP1 roda2 = new KendaraanP1();
        roda2.kendaraan = "Kendaraan Roda Dua";
        roda2.jenis = "Gunung";
        roda2.merk = "Polygon";
        roda2.warna = "Merah";
        roda2.ket = "2 Rusak";
        roda2.rusak();
        
        KendaraanP1 roda4 = new KendaraanP1();
        roda4.kendaraan = "Kendaraan Roda Empat";
        roda4.jenis = "Sedan";
        roda4.merk = "Toyota";
        roda4.warna = "Hitam";
        roda4.ket = "5 Jalan";
        roda4.jalan();
    }
}