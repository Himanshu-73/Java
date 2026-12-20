package day03;

class a21 {
    public void get(){
        System.out.println("Run");
    }
    public static void main(String[] args) {
        a21 obj=new a21();
        obj.get();
        obj.set();
    }
    public void set(){
        System.out.println("Eat");
    }
}
