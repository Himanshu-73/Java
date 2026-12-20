package day03;
class a18 {
    //Program to demonstrate the concept of class and object
    int age;
    String name;

    void display() {
        System.out.println("Name"+name);
        System.out.println("age"+ age);
        System.out.println();
    }
    public static void main(String[] args) {
        a18 s1=new a18();
        s1.name="Himanshu";
        s1.age=21;

        a18 s2=new a18();
        s2.name="Aarti";
        s2.age=25;
        s2.display();
        s1.display();
    }
    
}
