package Exams.day11;
import java.util.function.Function;
class Qb15 {
    public static void main(String[] args) {
        Function<Integer,String> status=num->num>33?"Pass":"Fail";
        System.out.println(status.apply(35));
    }   
}
