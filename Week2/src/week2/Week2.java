/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week2;
import java.util.Scanner;
/**
 *
 * @author TRI DUNG
 */
public class Week2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("====================Menu====================");
        System.out.print("Hay chon loai chuong trinh: ");
        System.out.println("1. Bai xep loai hoc luc");
        System.out.println("2. In bang cuu chuong");
        System.out.println("3. Tinh tong so nguyen duong");
        System.out.println("4. Tinh tong cua 100 so dau");
        System.out.println("5. Tinh tong cua so le trong 100 so dau");
        System.out.println("=============================================");
        int choice = sc.nextInt();

        //gpa >= 9.0
        //gpa 8-9 gioi
        //gpa 6.5 - 8.5 kha
        // gpa 5.0 - 6.5 trung binh
        // con lai la yeu
       
        
        switch (choice){
            case 1:
                System.out.println("ban da chon chuong trinh xep hoc luc");
                System.out.println("");
                System.out.println("nhap gpa");
            
            double gpa = sc.nextDouble();
            System.out.println("Nhap GPA: ");
            if (0.0<=gpa && gpa <=10.0){
            System.out.println("Diem hop le");
            if(gpa>=9.0){
                System.out.println("dat loai xuat sac");
            }
            else if(8<gpa && gpa<9){
                System.out.println("dat loai gioi");
            }
            else if(6.5<gpa && gpa<8.5){
                System.out.println("dat loai kha");
            }
            else if(5.0<gpa && gpa<6.5){
                System.out.println("dat loai trung binh");
            }
            else{
                System.out.println("dat loai yeu");
            }
        }
            else {
                System.out.println("diem khong hop le");
            }
            break;

            case 2:
                System.out.println("ban da chon bang cuu chuong");
                System.out.println("");
                System.out.println("Nhap bang cuu chuong");
                int x =sc.nextInt();
                System.out.println("");
                for(int i = 1;i<11;i++){
                    System.out.printf("%d x %d = %d \n", x, i, x*i);
                }
                break;
            case 3:
                System.out.println("ban da chon so nguyen duong");
                System.out.println("");
                System.out.println("chon 1 so n");
                int n = sc.nextInt();
                int sum =0;
                int i = 0;
                while(i<=n){
                    sum+=i;
                    i++;
                }
                System.out.println("");
                System.out.printf("tong so nguyen duong toi %d la %d ",n,sum);
                break;
            case 4:
                int b = 0;
                int a = 0;
                while (b<=100){
                    if(b%2==0){
                        b++;
                        continue;
                    }
                    a+=b;
                    b++;
                }
                System.out.println(a);
                break;
            
            case 0:
                System.out.println("ket thuc chuong trinh");
                break;
            default:
                System.out.println("yeu cau khong hop le");
        }
        sc.close();
    }
    
}
