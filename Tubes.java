import java.util.ArrayList;
import java.util.Scanner;

class Transaksi {
    String aksi, barang;
    double jumlah;
    Transaksi(String a, String b, double j) {
        aksi = a; barang = b; jumlah = j;
    }
}

public class Tubes {

    static Scanner sc = new Scanner(System.in);

    static String[] barang = {"Besi","Laptop","Rupiah"};

    static double[][] stok = {
        {50000, 0, 0},
        {0, 1000, 0},
        {0, 0, 100_000}
    };

    static ArrayList<Transaksi> riwayat = new ArrayList<>();

    public static void main(String[] args) {

        for (;;) {
            System.out.println("\n1.Ambil");
            System.out.println("2.Tambah Stok");  
            System.out.println("3.Stok");
            System.out.println("4.Tambah Barang");
            System.out.println("5.Hapus Barang");
            System.out.println("6.Keluar");
            System.out.print("Pilih: ");
            int menu = sc.nextInt();

            if (menu == 1) ambil();
            else if (menu == 2) tambahStok();
            else if (menu == 3) tampilStok();
            else if (menu == 4) tambahBarang();
            else if (menu == 5) hapusBarang();
            else if (menu == 6) break;
            else System.out.println("Menu salah");
        }
    }

    static void ambil() {
        System.out.println("Barang: ");
        String b = sc.next();

        System.out.println("Jenis (kg/buah/nominal): ");
        int j = jenisKeIndex(sc.next());
        if (j == -1) return;

        System.out.print("Jumlah: ");
        double n = sc.nextDouble();

        int i = cari(b);
        if (i != -1 && stok[i][j] >= n) {
            stok[i][j] -= n;
            riwayat.add(new Transaksi("AMBIL", b, n));
            System.out.println("Berhasil");
        } else System.out.println("Gagal");
    }

    static void tambahStok() {
        System.out.print("Barang: ");
        String b = sc.next();

        System.out.print("Jenis (kg/buah/nominal): ");
        int j = jenisKeIndex(sc.next());
        if (j == -1) return;

        System.out.print("Jumlah: ");
        double n = sc.nextDouble();

        int i = cari(b);
        if (i != -1) {
            stok[i][j] += n;
            riwayat.add(new Transaksi("TAMBAH", b, n));
            System.out.println("Berhasil");
        }
    }

    static void tambahBarang() {
        System.out.print("Nama barang baru: ");
        String nama = sc.next();

        String[] barangBaru = new String[barang.length + 1];
        double[][] stokBaru = new double[stok.length + 1][3];

        for (int i = 0; i < barang.length; i++) {
            barangBaru[i] = barang[i];
            for (int j = 0; j < 3; j++)
                stokBaru[i][j] = stok[i][j];
        }

        barangBaru[barang.length] = nama;

        barang = barangBaru;
        stok = stokBaru;

        System.out.println("Barang berhasil ditambahkan");
    }

    static void hapusBarang() {
        System.out.print("Nama barang yang dihapus: ");
        String nama = sc.next();

        int index = cari(nama);
        if (index == -1) {
            System.out.println("Barang tidak ditemukan");
            return;
        }

        String[] barangBaru = new String[barang.length - 1];
        double[][] stokBaru = new double[stok.length - 1][3];

        int k = 0;
        for (int i = 0; i < barang.length; i++) {
            if (i != index) {
                barangBaru[k] = barang[i];
                for (int j = 0; j < 3; j++)
                    stokBaru[k][j] = stok[i][j];
                k++;
            }
        }

        barang = barangBaru;
        stok = stokBaru;

        System.out.println("Barang berhasil dihapus");
    }

    static void tampilStok() {
        for (int i = 0; i < barang.length; i++) {
            if (stok[i][0] > 0)
                System.out.println(barang[i] + " (KG)      : " + stok[i][0]);
            if (stok[i][1] > 0)
                System.out.println(barang[i] + " (BUAH)    : " + stok[i][1]);
            if (stok[i][2] > 0)
                System.out.println(barang[i] + " (NOMINAL) : " + stok[i][2]);
        }
    }

    static int cari(String b) {
        for (int i = 0; i < barang.length; i++)
            if (barang[i].equalsIgnoreCase(b)) return i;
        return -1;
    }

    static int jenisKeIndex(String jenis) {
        if (jenis.equalsIgnoreCase("kg")) return 0;
        if (jenis.equalsIgnoreCase("buah")) return 1;
        if (jenis.equalsIgnoreCase("nominal")) return 2;
        System.out.println("Jenis tidak valid");
        return -1;
    }
}