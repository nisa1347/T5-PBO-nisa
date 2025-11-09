/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nomor7;


public class main {
    
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        
        System.out.println("contoh i++ :");
        while(i < 5){
            System.out.println("Nilai i : " + i);
            i++;//post increment
        }
        
        System.out.println("\ncontoh ++i : ");
        while(j < 5){
            ++j;//pre increment
            System.out.println("nilai i : " + j);
        }
    }
}
