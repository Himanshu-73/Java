package day13;
import java.util.*;
import java.util.stream.Collectors;
class b24 {
    public static void main(String[] args) {
        List<String> names=Arrays.asList("Rahul","Amit","Neha");
        String result=names.stream().collect(Collectors.joining(","));

        System.out.println(result);
    }
    
}
