package day_01_Basics;
class A02Datatypes {
    public static void main(String[] args){
        int a=4;
        float b=333.33f;
        double d=23.44444d;
        String s= "My Name is Khan";
        char c='p';
        Boolean e=true;
        System.out.println(a);
        System.out.println(b);
        System.out.println(d);
        System.out.println(s);
        System.out.println(c);
        System.out.println(e);
        //Use string names
        String fname="Himanshu";
        String Lname="Sahu";
        System.out.println("My Full Name is: "+ fname + " " + Lname);
        // Identifier
        boolean isJavaGood =true;
        boolean isJavaBad =false;
        System.out.println("My opinion is Java Good: " + isJavaGood);
        System.out.println("My opinion is Java bad: " + isJavaBad);
        //final keyword make a variable fixed cant change before or after
        final int j=4;
        System.out.println("value of a: " +a);
    }
    
}
