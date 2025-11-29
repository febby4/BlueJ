class pakai_this{
    String nama;
    int umur;
    
    void data(String nama, int umur){
        this.nama = nama;
        this.umur = umur;
    }
    
    public void info(){
        System.out.println("Nama : "+nama);
        System.out.println("Umur : "+umur);
    }
    
    public static void main(String[] args){
        tanpa_this kons = new tanpa_this();
        kons.data ("Febby", 20);
        kons.info();
    }
}