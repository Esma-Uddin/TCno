/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.tckimlikno;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class TCkimlikNo {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("TC gir");
       Long tc = input.nextLong();
        int[] tcdizi = new int[11];
        int i = 0;
        while (tc > 0) {
            tcdizi[i] = (int) (tc % 10);
            tc = tc / 10;
            i++;
        }
        int toplam = 0;
        for (int j = 0; j < tcdizi.length; j++) {
            toplam += tcdizi[j];
            
        }
        if (toplam % 10 == tcdizi[0] && i == 11 && tcdizi[10]!=0) {
            System.out.println("tcno gecerlidir");
            
        }
        else{System.out.println("gecerli degil");}
    }
}
