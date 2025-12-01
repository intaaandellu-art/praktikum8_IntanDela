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

public class passbyreferences {
    // Method yang mengisi array yang diteruskan
    // sehingga menjadi barisan 6, 12, 24, 48, 96 (perkalian 2 beruntun)
    public static void generateBarisan(int[] arr) {
        if (arr == null || arr.length == 0) return;
        int nilai = 6;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = nilai;
            nilai *= 2;
        }
    }
    
    public static void main(String[] args) {
        // array sebanyak 5 
        int[] barisan = new int[5];

        // Panggil method yang mengisi array ->  pass-by-reference
        generateBarisan(barisan);

        // hasil
        System.out.println("Barisan yang dihasilkan: \n" + Arrays.toString(barisan));

        // Penjelasan 
        System.out.println("\nCatatan: Java 'pass-by-value' untuk variabel primitif,");
        System.out.println("tetapi ketika kita meneruskan referensi ke objek (seperti array),");
        System.out.println("method dapat memodifikasi isi objek tersebut sehingga efeknya terlihat di pemanggil.");
       
    }
    
}
