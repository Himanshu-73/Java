package day05;
class Calculator {
    int calculation(int a, int b){
        return a+b;
    }
    int calculation(int a, int b, int c){
        return a+b+c;
    }
    double calculation(double a, double b){
        return a*b;
    }

}
class MethodOverloading {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        System.out.println(obj.calculation(2,4));
        System.out.println(obj.calculation(10,20,30));
        System.out.println(obj.calculation(2.25,50.0));
    }
}
