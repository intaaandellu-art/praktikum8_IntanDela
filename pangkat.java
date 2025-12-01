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

public class pangkat {
    
    public static long pow(long base, int exp) {
        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan basis/angka (integer): ");
        long base = sc.nextLong();
        System.out.print("Masukkan pangkat (non-negatif integer): ");
        int exp = sc.nextInt();
        if (exp < 0) {
            System.out.println("Pangkat negatif tidak didukung pada saat ini.");
        } else {
            System.out.println(base + " ^ " + exp + " = " + pow(base, exp));
        }
        sc.close();
        
    }
    
}
