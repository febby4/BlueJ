public class final_p3{
    //kelas indukfinal
    int angka = 23;
    int bilangan = 4;
    
    public final void MethodeFinal(){
        System.out.println("Ini methode methodeFinal dari kelas final_p3");
    }
    
    public void variableFinal(){
        //konstraktor
        //angka = 9; /*kalau di aktifkan akan terjadi error*/
        //angka = 8; /*kalau di aktifkan tidak akan terjadi error*/
        System.out.println("Ini methode variableFinal dari kelas final_p3");
    }
    
    public static void main(String [] args){
        final_p3 f = new final_p3();
        f.MethodeFinal();
        f.variableFinal();
        System.out.println ("Angka      : " +f.angka);
        System.out.println ("Bilangan   : " +f.bilangan);
    }
}