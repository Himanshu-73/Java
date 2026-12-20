package day02_java;
import java.util.Scanner;
class a11 {
    // public static void main(String[] args) {
    //     int a=100;
    //     int b=150;
    //     int c=300;
    //     if(a>b || c>b){
    //         System.out.println("print condition is true");
    //     }
    // }
    // This is a simple login program that checks if the entered username and password match the predefined values.
    public static void main(String[] args) {
        String preid="abc";
        String prepass="xyz";
        Scanner sc=new Scanner(System.in);
        String postid;
        String postpass;
        postid=sc.nextLine();
        postpass=sc.nextLine();
        if(postid.equals(preid) && postpass.equals(prepass)){
            System.out.println("Login successful");
        }
        else{
            System.out.println("Login failed");
        }
    }
}
