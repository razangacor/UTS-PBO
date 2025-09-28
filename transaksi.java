
package models;

public class transaksi{
    
    public penyewa penyewa;
    public mobil mobil;
    public int lamaSewa;
    public double totalBiaya;

    public transaksi(penyewa penyewa, mobil mobil, int lamaSewa) {
        this.penyewa = penyewa;
        this.mobil = mobil;
        this.lamaSewa = lamaSewa;
        this.totalBiaya = lamaSewa * mobil.hargaSewa;
    }

    public String toString() {
        return "Penyewa: " + penyewa.nama + "\nKendaraan: " + mobil.merk + " " + mobil.tipe +
               "\nLama Sewa: " + lamaSewa + " hari\nTotal Biaya: Rp" + totalBiaya;
    }
}
    
