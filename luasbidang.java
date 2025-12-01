/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package faktorial;

/**
 *
 * @author intan
 */
import java.util.Scanner;

class PersegiPanjang {
    double lebar;
    double tinggi;

    public PersegiPanjang(double lebar, double tinggi) {
        this.lebar = lebar;
        this.tinggi = tinggi;
    }

    public double luas() {
        return lebar * tinggi;
    }
}

public class luasbidang {
    // Menghitung luas area hitam 
    public static double hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        double luasHitam = luar.luas() - dalam.luas();
        // tidak negatif
        if (luasHitam < 0) luasHitam = 0;
        return luasHitam;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("== Hitung Luas Bidang Berwarna Hitam ==");
        System.out.println("Masukkan ukuran persegi panjang luar :");
        System.out.print("  Lebar luar  = ");
        double lebarLuar = sc.nextDouble();
        System.out.print("  Tinggi luar = ");
        double tinggiLuar = sc.nextDouble();

        System.out.println("\nMasukkan ukuran persegi panjang dalam (area putih di dalam):");
        System.out.print("  Lebar dalam  = ");
        double lebarDalam = sc.nextDouble();
        System.out.print("  Tinggi dalam = ");
        double tinggiDalam = sc.nextDouble();
        
        PersegiPanjang luar = new PersegiPanjang(lebarLuar, tinggiLuar);
        PersegiPanjang dalam = new PersegiPanjang(lebarDalam, tinggiDalam);

        double luasHitam = hitungLuasHitam(luar, dalam);

        System.out.printf("\nLuas persegi panjang luar = %.2f\n", luar.luas());
        System.out.printf("Luas persegi panjang dalam = %.2f\n", dalam.luas());
        System.out.printf("Luas bidang berwarna hitam = %.2f\n", luasHitam);

        sc.close();
  
    }
    
}
