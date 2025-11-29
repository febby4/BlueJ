public class static2_p3{
    int a = 10;
    public static void biasa(){
        //a = 0; 
        //variabel "a" tdk bisa di pakai kecuali objek
        int b = 5;
        System.out.println("Nilai B : " +b);
        
        static2_p3 ms = new static2_p3();
        System.out.println("Nilai A : " +ms.a);
        //untuk mengakses nilai "a" harus di instansiasi dulu
    }
    
    public static void main(String [] args){
        static2_p3.biasa();
        //untuk memanggilnya tidk perlu pake objek
        biasa();
        //langsung panggil
    }
}