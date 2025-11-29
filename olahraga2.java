public class olahraga2{
    String olahraga = "Bola";
    int jmlh1 = 11, 
        jmlh2 = 12,
        hasil;

    String nama(){
        return olahraga;
    }

    int jumlah(){
        hasil = jmlh1 + jmlh2;
        return hasil;
    }
    
    public static void main(String[] args){
        olahraga2 data = new olahraga2();
        System.out.println("Nama Olahraga : "+data.nama());
        System.out.println("Jumlah Pemain Voli dan Voli Pantai : "+data.jumlah()+ "Pemain");
    }
}