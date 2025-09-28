package models;

public class mobil {
    String platNomor,merk,tipe;
    double hargaSewa;
    
    
    public mobil(String platNomor,String merk,String tipe,double hargaSewa){
        this.platNomor = platNomor;
        this.merk = merk;
        this.tipe = tipe;
        this.hargaSewa = hargaSewa;
    }
    
    public String toString(){
        return platNomor + " | " + merk + " " + tipe + " | Rp" + hargaSewa + "/hari";
    }
    
}
