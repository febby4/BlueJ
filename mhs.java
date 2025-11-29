//konstraktor dan parameter

class mhs{
    String nama, npm;
    int tugas, uts, uas;
    
    mhs(String nama, String npm){
        this.nama = nama;
        this.npm = npm;
    }
    
    mhs(int tugas, int uts, int uas){
        this.tugas = tugas;
        this.uts = uts;
        this.uas = uas;
    }
    
    double total(){
        return (0.2*tugas)+(0.3*uts)+(0.5*uas);
    }
    
    void tampil1(){
        System.out.println("Nama Mhs : "+this.nama);
        System.out.println("NPM Mhs : "+this.npm);
    }
    
    void tampil2(){
        System.out.println("Nilai Tugas : "+this.tugas);
        System.out.println("Nilai UTS : "+this.uts);
        System.out.println("Nilai UAS : "+this.uas);
        System.out.println("Nilai Akhir : "+this.total());
    }
}