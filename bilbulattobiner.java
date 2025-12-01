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

public class bilbulattobiner {
    // Konversi bilangan bulat (positif) ke biner (string)
    public static String toBinary(int n) {
        if (n == 0) return "0";
        StringBuilder sb = new StringBuilder();
        int num = Math.abs(n);
        while (num > 0) {
            sb.append(num % 2);
            num /= 2;
        }
        if (n < 0) sb.append('-'); // tanda negatif bila diperlukan
        return sb.reverse().toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat: ");
        int n = sc.nextInt();
        System.out.println("Biner: " + toBinary(n));
        sc.close();
        
    }
    
}
