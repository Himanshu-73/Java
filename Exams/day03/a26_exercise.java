package Exams.day03;

class Rectangle{
    int width;
    int height;

    int calcArea(){
        return width*height;
    }
}
class Q26 {
    public static void main(String[] args) {
        Rectangle s1= new Rectangle();
        s1.width=4;
        s1.height=5;
        System.out.println("Area:"+s1.calcArea());
    }
}


