/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package nomor1;

import java.util.Scanner;

public class BillbesarKecil {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int[] angka = new int[10];
        int besar, kecil;
        
        System.out.println("Masukkan 10 bilangan: ");
        for(int i = 0; i < 10; i++){
            System.out.print("Bilangan ke-" + (i + 1) + ": ");
            angka[i] = input.nextInt();
        }
        
        besar = angka[0];
        kecil = angka[0];
        
        for(int i = 0; i < 10; i++){
            if(angka[i] > besar) besar = angka[i];
            if(angka[i] < kecil) kecil = angka[i];
        }
        
        System.out.println("\nBilangan Terbesar : " + besar);
        System.out.println("Bilangan Terkecil : " + kecil);
    }
    
}
