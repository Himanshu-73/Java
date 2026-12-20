package day06;

import java.io.FileInputStream;

class a46 {
    public static void main(String[] args) {
        try {
            FileInputStream fis =new FileInputStream("D\\a.txt");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
