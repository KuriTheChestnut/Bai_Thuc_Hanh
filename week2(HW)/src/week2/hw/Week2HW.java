/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week2.hw;
import java.util.Scanner;
/**
 *
 * @author TRI DUNG
 */
public class Week2HW {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        /*
        bai 1: kiem tra nam nhuan va so ngay trong thang
        */
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so nam: ");
        int year = sc.nextInt();
        System.out.println("=======================================");
        System.out.print("Nhap so thang:");
        int month = sc.nextInt();
        System.out.println("=======================================");
        if (year%4==0 && year%4!=100){
            System.out.println("Day la nam nhuan!");
            System.out.println("");
        switch(month){
            case 1:
                System.out.println("Thang 1 co 31 ngay");
                break;
            case 2:
                System.out.println("Thang 2 co 29 ngay");
                break;
            case 3:
                System.out.println("Thang 3 co 31 ngay");
                break;
            case 4:
                System.out.println("Thang 4 co 30 ngay");
                break;
            case 5:
                System.out.println("Thang 5 co 31 ngay");
                break;
            case 6:
                System.out.println("Thang 6 co 31 ngay");
                break;
            case 7:
                System.out.println("Thang 7 co 29 ngay");
                break;
            case 8:
                System.out.println("Thang 8 co 31 ngay");
                break;
            case 9:
                System.out.println("Thang 9 co 30 ngay");
                break;
            case 10:
                System.out.println("Thang 10 co 31 ngay");
                break;
            case 11:
                System.out.println("Thang 11 co 30 ngay");
                break;
            case 12:
                System.out.println("Thang 12 co 31 ngay");
                break;
        }
        }
        else{
            System.out.println("Day la nam khong nhuan!");
            System.out.println("");
            switch(month){
            case 1:
                System.out.println("Thang 1 co 31 ngay");
                break;
            case 2:
                System.out.println("Thang 2 co 28 ngay");
                break;
            case 3:
                System.out.println("Thang 3 co 31 ngay");
                break;
            case 4:
                System.out.println("Thang 4 co 30 ngay");
                break;
            case 5:
                System.out.println("Thang 5 co 31 ngay");
                break;
            case 6:
                System.out.println("Thang 6 co 31 ngay");
                break;
            case 7:
                System.out.println("Thang 7 co 29 ngay");
                break;
            case 8:
                System.out.println("Thang 8 co 31 ngay");
                break;
            case 9:
                System.out.println("Thang 9 co 30 ngay");
                break;
            case 10:
                System.out.println("Thang 10 co 31 ngay");
                break;
            case 11:
                System.out.println("Thang 11 co 30 ngay");
                break;
            case 12:
                System.out.println("Thang 12 co 31 ngay"); 
                break;
        }
        }
        sc.close();
    }
    
}
