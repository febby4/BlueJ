public class static_p3{
    static int bilangan = 0;
    int angka = 0;
    
    public void perubahan(){
        bilangan += 10;
        angka += 10;
        System.out.println ("Nilai Bilangan : " +bilangan);
        System.out.println ("Nilai Angka    : " +angka);
    }

    public static void main(String [] args){
        static_p3 vs1 = new static_p3();
        vs1.perubahan();
        static_p3 vs2 = new static_p3();
        vs2.perubahan();
    }
}