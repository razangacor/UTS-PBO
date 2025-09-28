package system;
import java.util.*;
import models.*;
public class sistemTambah {
    
    Scanner input = new Scanner(System.in);
    public sistemReservasi reservasi = new sistemReservasi();
    
    public void tambahMobil() {
        System.out.print("Plat Nomor: ");
        String plat = input.nextLine();
        System.out.print("Merk: ");
        String merk = input.nextLine();
        System.out.print("Tipe: ");
        String tipe = input.nextLine();
        System.out.print("Harga Sewa per Hari: ");
        double harga = input.nextDouble();
        input.nextLine();

        reservasi.daftarMobil.add(new mobil(plat, merk, tipe, harga));
        System.out.println("Kendaraan berhasil ditambahkan!");
    }
    
     public void tampilMobil() {
        if (reservasi.daftarMobil.isEmpty()) {
            System.out.println("Belum ada kendaraan.");
        } else {
            for (int i = 0; i < reservasi.daftarMobil.size(); i++) {
                System.out.println((i+1) + ". " + reservasi.daftarMobil.get(i));
            }
        }
    }
    
     public void tambahPenyewa(){
        System.out.print("Nama: ");
        String nama = input.nextLine();
        System.out.print("No KTP: ");
        String ktp = input.nextLine();
        System.out.print("No Telp: ");
        String telp = input.nextLine();

        reservasi.daftarPenyewa.add(new penyewa(nama, ktp, telp));
        System.out.println("Penyewa berhasil ditambahkan!");
     }
     
     public void tampilPenyewa() {
        if (reservasi.daftarPenyewa.isEmpty()) {
            System.out.println("Belum ada penyewa.");
        } else {
            for (int i = 0; i < reservasi.daftarPenyewa.size(); i++) {
                System.out.println((i+1) + ". " + reservasi.daftarPenyewa.get(i));
            }
        }
    }
     
     public void sewaMobil(){
         if(reservasi.daftarMobil.isEmpty() || reservasi.daftarPenyewa.isEmpty()){
             System.out.println("Data Mobil atau Penyewa Masih kosong!");
             return;
         }
         System.out.println("Pilih Penyewa : ");
         tampilPenyewa();
         int idxPenyewa = input.nextInt() - 1;
         input.nextLine();
         
         System.out.println("Pilih Mobil : ");
         tampilMobil();
         int idxMobil = input.nextInt() -1 ;
         input.nextLine();
         
         System.out.println("Lama Sewa (hari) : ");
         int lama = input.nextInt() ;
         input.nextLine();
         
         transaksi transaksi = new transaksi(reservasi.daftarPenyewa.get(idxPenyewa),reservasi.daftarMobil.get(idxMobil),lama);
         reservasi.daftarTransaksi.add(transaksi);
         System.out.println("Transaksi Sukses");
         System.out.println("transaksi");
     }
     
     
      public void tampilTransaksi() {
        if (reservasi.daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
        } else {
            for (int i = 0; i < reservasi.daftarTransaksi.size(); i++) {
                System.out.println("\nTransaksi " + (i+1) + ":\n" + reservasi.daftarTransaksi.get(i));
            }
        }
    }
     
}
