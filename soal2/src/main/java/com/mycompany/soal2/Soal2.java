/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soal2;

/**
 *
 * @author firasy
 */
import java.util.Scanner;
public class Soal2 {

   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double biayaDasar = 0;
        double biayaTambahan = 0;

        System.out.print("Masukkan jumlah komputer: ");
        int jumlah = input.nextInt();
        
        System.out.print("Masukkan jumlah peripheral: ");
        int peripheral = input.nextInt();
        input.nextLine();
        System.out.print("Servis dalam jam kerja? (y/n): ");
        String jamKerja = input.nextLine();
        
        System.out.print("Bersedia antar-jemput? (y/n): ");
        String antar = input.nextLine();


        
        if (jumlah >= 1 && jumlah <= 2) {
            biayaDasar = 50;
            biayaTambahan = 0;
            System.out.println("Kategori: 1-2 komputer");
        }
        else if (jumlah >= 3 && jumlah <= 10) {
            biayaDasar = 100;
            biayaTambahan = 10 * peripheral;
            System.out.println("Kategori: 3-10 komputer");
        }
        else if (jumlah > 10) {
            biayaDasar = 500;
            biayaTambahan = 10 * peripheral;
            System.out.println("Kategori: >10 komputer");
        }
        else {
            System.out.println("Jumlah komputer tidak valid!");
            return;
        }
        
    
        if (jamKerja.equals("n")) {
            biayaDasar = biayaDasar * 2;
            System.out.println("Luar jam kerja: biaya dasar jadi 2x");
        }
        
    
        double total = biayaDasar + biayaTambahan;
        System.out.println("Biaya dasar: $" + biayaDasar);
        System.out.println("Biaya tambahan: $" + biayaTambahan);
        System.out.println("Subtotal: $" + total);
        
      
        if (antar.equals("y")) {
            total = total / 2; 
            System.out.println("Antar-jemput: diskon 50%");
        }
        
       
        System.out.println("\nTOTAL BIAYA: $" + total);
    }
}