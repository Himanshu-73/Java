package day02_java;
import java.util.*;
class a13 {
    // This is a simple program that prints all even numbers less than a given number.
    public static void main(String[] args) {
        int no =2;
        System.out.println("Enter a number for which less than even no. are print");
        Scanner sc= new Scanner(System.in);
        no=sc.nextInt();
        sc.close();
        int i=2;
        while(i<=no){
            System.out.println("The Even no. are" + i);
            i=i+2;
        }
    }
}
