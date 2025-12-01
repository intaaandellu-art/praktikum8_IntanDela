/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package faktorial;

/**
 *
 * @author intan
 */
import java.util.Locale;
import java.util.Scanner;

class KasirObj {
    private double harga;
    private int jumlah;
    private double diskon; 

    // Constructor jika hanya harga yang diketahui (jumlah default 1, diskon 0)
    public KasirObj(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }
    // Constructor jika harga dan jumlah diketahui (diskon 0)
    public KasirObj(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }
    // Constructor jika semua data diketahui (harga, jumlah, diskon)
    public KasirObj(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }
    
    public double getTotal() {
        double subtotal = harga * jumlah;
        double potongan = subtotal * (diskon / 100.0);
        return subtotal - potongan;
    }
    
    @Override
    public String toString() {
        return String.format(Locale.US, "Harga=%.2f, Jumlah=%d, Diskon=%.2f%%, Total=%.2f",
        harga, jumlah, diskon, getTotal());
    }
}
    
public class kasir {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("penggunaan overload constructor KasirObj:");
        
        // hanya harga
        KasirObj k1 = new KasirObj(5000);
        System.out.println("KasirObj 1: " + k1);

        // harga + jumlah
        KasirObj k2 = new KasirObj(7500, 3);
        System.out.println("KasirObj 2: " + k2);

        // harga + jumlah + diskon
        KasirObj k3 = new KasirObj(10000, 2, 10); // diskon 10%
        System.out.println("KasirObj 3: " + k3);
        
        // Interaktif/ pengguna bisa memasukkan data
        System.out.println("\ninteraktif: masukkan data barang:");
        System.out.print("Harga: ");
        double harga = sc.nextDouble();
        System.out.print("Jumlah: ");
        int jumlah = sc.nextInt();
        System.out.print("Diskon (persen): ");
        double diskon = sc.nextDouble();
        KasirObj kUser = new KasirObj(harga, jumlah, diskon);
        System.out.println("Total yang harus dibayar: " + kUser.getTotal());
        sc.close();
        
    }
    
}
