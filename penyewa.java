package models;

public class penyewa {
    String nama,noKtp,hp;
    public penyewa(String nama, String noKtp, String hp){
        this.nama = nama;
        this.noKtp = noKtp;
        this.hp = hp;
    }
    
    public String toString() {
        return nama + " | KTP: " + noKtp + " | Telp: " + hp;
    }
    
}
