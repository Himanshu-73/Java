package Exams.day12;
import java.util.*;
class Qb24 {
    public static void main(String[] args) {
        List<Integer> num=new ArrayList<>(List.of(1,5,7,9,11));
        num.stream().map(n->n*n).forEach(System.out::println);
    }
    
}
