/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.soal3;

/**
 *
 * @author firasy
 */
import java.util.Scanner;
public class Soal3 {

    public static void main(String[] args) {
       String[] accountNumbers = {"ACC001", "ACC002", "ACC003", "ACC004"};
        String[] statusCodes = {"valid", "valid", "invalid", "valid"};
        int acc = 4;
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan nomor account: ");
        String inputAccount = input.nextLine();
        
        int index = -1;
        for (int i = 0; i < acc; i++) {
            if (accountNumbers[i].equals(inputAccount)) {
                index = i;
            }
        }
        
        if (index != -1 && statusCodes[index].equals("valid")) {
            System.out.print("Masukkan biaya servis: Rp ");
            double biaya = input.nextDouble();
            
            System.out.println("\n=== INVOICE ===");
            System.out.println("Account Number: " + accountNumbers[index]);
            System.out.println("Amount of Sale: Rp " + biaya);
        } 
        else {
            if (index == -1) {
                System.out.println("Account tidak ditemukan!");
            } else {
                System.out.println("Status account tidak valid!");
            }
        }
        
    }
}

