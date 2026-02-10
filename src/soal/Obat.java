package soal;
import java.util.Scanner;
//BY KAEL.

public class Obat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah obat: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[][] daftarObat = new String[n][7];
        
        for (int i = 0; i < n; i++) {
            System.out.println("\nData Obat ke-" + (i+1));
            System.out.print("Kode Obat   : ");
            daftarObat[i][0] = sc.nextLine();
            System.out.print("Nama Obat   : ");
            daftarObat[i][1] = sc.nextLine();
            System.out.print("Harga Obat  : ");
            daftarObat[i][2] = sc.nextLine();
            System.out.print("Jumlah Beli : ");
            daftarObat[i][3] = sc.nextLine();
            System.out.print("Jumlah Harga: ");
            daftarObat[i][4] = sc.nextLine();
            System.out.print("Discount : ");
            daftarObat[i][5] = sc.nextLine();
            System.out.print("Total Harga : ");
            daftarObat[i][6] = sc.nextLine();
        }

        System.out.println("\n============================================================================");
        System.out.printf("%-8s %-15s %-12s %-12s %-12s %-12s\n", 
                          "Kode", "Nama Obat", "Jumlah Beli","Jumlah Harga","Harga Disc", "Total");
        System.out.println("============================================================================");

        int TotalHarga = 0;

        for (int i = 0; i < n; i++) {
            String kode = daftarObat[i][0];
            String nama = daftarObat[i][1];
            int harga = Integer.parseInt(daftarObat[i][2]);
            int jumlahbeli = Integer.parseInt(daftarObat[i][3]);

            int jumlahharga = harga * jumlahbeli;
            double diskon = (jumlahbeli > 5) ? 0.1 : 0.0;
            int hargaDisc = (int)(harga - (harga * diskon));
            int total = hargaDisc * jumlahbeli;
            
            TotalHarga += total;

            System.out.printf("%-8s %-15s %-12d %-12d %-12d %-12d\n",
                              kode, nama, jumlahbeli, jumlahharga, hargaDisc, total);
        }

        System.out.println("============================================================================");
        System.out.printf("%-49s %-12s %-12d\n", "", "Total Harga", TotalHarga);
    }
}
