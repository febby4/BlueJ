import java.util.Scanner;

class method2_p4{
    public static void main (String [] xx){
        Scanner test = new Scanner (System.in);
        method1_p4 a = new method1_p4();
        
        System.out.print ("Masukan Nama     : ");
        a.nama = test.nextLine();
        System.out.print ("Masukan Alamat   : ");
        a.alamat = test.next();
        System.out.print ("Masukan No. Telp : +62 ");
        a.tel = test.nextInt();
        
        System.out.print ("Masukan Biaya Pendaftaran \tRp. ");
        a.daftar = test.nextInt();
        System.out.print ("Masukan Biaya Obat \t\tRp. ");
        a.obat = test.nextInt();
        System.out.print ("Masukan Biaya Vitamin \t\tRp. ");
        a.vitamin = test.nextInt();
        
        a.data();
        System.out.print ("\nTotal Biaya yang di Bayar Pasien \tRp. "
        +a.admin());
    }
}