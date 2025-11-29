class olahraga{
    String nama, alat;

    public static void main(String[] args){
        olahraga Bola = new olahraga();
        System.out.println("===== Voli =====");
        Bola.Voli();
        System.out.println("===== Basket =====");
        Bola.Basket();
    }

    void Voli(){
        nama = "Voli";
        alat = "Jaring Net";
        System.out.println("Nama olahraga pertama adalah : "+nama);
        System.out.println("Alat pendukung : "+alat);
    }
    void Basket(){
        nama = "Basket";
        alat = "Ring";
        System.out.println("Nama olahraga kedua adalah : "+nama);
        System.out.println("Alat pendukung : "+alat);
    }
}