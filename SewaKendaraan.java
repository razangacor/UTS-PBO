package sewakendaraan;
import java.util.*;
import system.*;
public class SewaKendaraan {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        sistemTambah tambah = new sistemTambah();
        int pilihan =0;
        do {
            System.out.println("\n=== SISTEM RESERVASI KENDARAAN ===");
            System.out.println("1. Tambah Kendaraan");
            System.out.println("2. Tambah Penyewa");
            System.out.println("3. Lihat Kendaraan");
            System.out.println("4. Lihat Penyewa");
            System.out.println("5. Sewa Kendaraan");
            System.out.println("6. Lihat Transaksi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1: tambah.tambahMobil();
                break;
                case 2: tambah.tambahPenyewa(); 
                break;
                case 3: tambah.tampilMobil();
                break;
                case 4: tambah.tampilPenyewa();
                break;
                case 5: tambah.sewaMobil();
                break;
                case 6: tambah.tampilTransaksi();
                break;
                case 0: System.out.println("Terima kasih!");
                break;
                default: System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
    }
    
