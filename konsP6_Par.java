class konsP6_Par{
    String nama;
    int umur;
    
    konsP6_Par(String nama1, int umur1){
        this.nama = nama1;
        this.umur = umur1;
        
    }
    
    public void info(){
        System.out.println("Nama : "+this.nama);
        System.out.println("Umur : "+this.umur+ "Tahun");
    }
}