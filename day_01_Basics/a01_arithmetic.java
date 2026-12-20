package day_01_Basics;
import java.util.Scanner;

class a01 {
    public static void main(String[] args) {
        System.out.println("Hello ");
        //var declaration
        int a, b, c, e;
        try(Scanner sc =new Scanner(System.in)){
            a=sc.nextInt();
            System.out.println("Enter the value of b");
            b=sc.nextInt();
        }
        c= a + b;
        e= a - b;
        System.out.println("SUM is:" + c);
        System.out.println("The sub value is " + e);
        //dynamic value intake
        int d=a*b;
        System.out.println("The multi value is " +d);
        System.out.println("The div value is " + a/b);
        System.out.println("The mod value is " + a%b);
        System.out.println("The value of a is " + a);
    }   
    
}
//why psvm is used and is necessary in java?The `psvm` stands for "public static void main(String[] args)" in Java.
//It is the entry point of any Java application. When you run a Java program, the Java Virtual Machine (JVM) looks for this method to start executing the code.
//newer versions of Java (from Java 11 onwards) allow you to write a Java program without explicitly defining the `main` method, but it is still a good practice to include it for clarity and compatibility with older versions.

