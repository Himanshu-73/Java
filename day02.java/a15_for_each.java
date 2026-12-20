package day02_java;
class a15 {
    //Program to demonstrate the use of for-each loop
    public static void main(String[] args) {
        String fruits[]={ "Apple", "Banana","Cherry"};
        System.out.println(fruits[0]);
        System.out.println( "---------");
        for(String fruit: fruits){
            System.out.println(fruit);
        }
        int nums[]={1, 2 ,3};
        System.out.println(nums[0]);
        System.out.println("---------");
        for(int num:nums){
            System.out.println(num);
        }
    }
}
