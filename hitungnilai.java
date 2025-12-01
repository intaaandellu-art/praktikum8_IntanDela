/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package faktorial;

/**
 *
 * @author intan
 */
import java.util.Arrays;
import java.util.Scanner;

class Statistik {
    private double[] nilai;
    
    // Constructor menerima sejumlah nilai (varargs)
    public Statistik(double... vals) {
        // Simpan salinan untuk enkapsulasi
        this.nilai = Arrays.copyOf(vals, vals.length);
    }

    // Menghitung rata-rata
    public double rataRata() {
        if (nilai.length == 0) return 0;
        double jumlah = 0;
        for (double v : nilai) jumlah += v;
        return jumlah / nilai.length;
    }

    // Mengembalikan salinan nilai
    public double[] getNilai() {
        return Arrays.copyOf(nilai, nilai.length);
    }
}

public class hitungnilai {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("== Program Rata-rata dari Constructor ==");
        System.out.print("Masukkan banyak nilai yang akan diinput: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah nilai harus lebih dari 0.");
            sc.close();
            return;
        }

        double[] masukan = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Masukkan nilai ke-%d: ", i + 1);
            masukan[i] = sc.nextDouble();
        }

        // Membuat objek Statistik dengan mengirimkan nilai lewat constructor
        Statistik stat = new Statistik(masukan);

        // Menampilkan nilai-nilai dan rata-rata
        System.out.println("\nNilai yang dikirimkan:");
        for (double v : stat.getNilai()) {
            System.out.print(v + " ");
        }
        System.out.printf("\nRata-rata = %.2f\n", stat.rataRata());
        sc.close();
        
    }
    
}
