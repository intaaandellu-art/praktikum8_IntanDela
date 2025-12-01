/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package faktorial;

/**
 *
 * @author intan
 */
import java.math.BigInteger;
import java.util.Scanner;

public class faktorial {
    // Menghitung faktorial menggunakan BigInteger agar aman untuk n besar
    public static BigInteger factorial(int n) {
        BigInteger res = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            res = res.multiply(BigInteger.valueOf(i));
        }
        return res;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan n untuk faktorial : ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            System.out.println(n + "! = " + factorial(n));
        }
        sc.close();
    }
    
}
