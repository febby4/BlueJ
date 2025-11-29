class Lingkaran_P1{
    final static double PI = 3.14;
    double jarijari;
    
    Lingkaran_P1 (double r){
        jarijari = r;
    }
    
    double getKeliling(){
        double keliling;
        keliling = 2 * jarijari * PI;
        return keliling;
    }
    
    double getLuas(){
        double luas;
        luas = PI * jarijari * jarijari;
        return luas;
    }
}