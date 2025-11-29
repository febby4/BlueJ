public class method1_p4{
    int daftar, obat, vitamin, tel;
    int total;
    String nama, alamat;
    
    void data(){
        System.out.println("\nNama Pasien   \t " +nama);
        System.out.println("Alamat Pasien   " +alamat);
        System.out.println("No.Telp Pasien  " +tel);
    }
    
    int admin(){
        total = daftar + obat + vitamin;
        return total;
    }
}