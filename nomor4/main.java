/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor4;

import java.util.Scanner;

public class main {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Msukkan banyak angka: ");
        int n = input.nextInt();
        
        int total = 0;
        int angka = 1;
        
        for(int i = 1; i <= n; i++){
            System.out.print(angka + " ");
            total += angka;
            angka += 2;
        }
        System.out.println("\nTotal penjumlahan: " + total);
    }
}
