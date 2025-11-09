/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor2;

import java.util.Scanner;

public class main {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah bilangan : ");
        int n = input.nextInt();
        
        int jmlh = 0;
        for(int i = 1; i <= n; i++){
            System.out.print("bilangan ke-" + i + ": ");
            int bill = input.nextInt();
            jmlh += bill;
        }
        double rata = (double) jmlh / n;
        System.out.println("\nTotal jumlah : " + jmlh);
        System.out.println("Rata-rata : " + rata);
    }
}
