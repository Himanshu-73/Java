package Exams.day11;
import java.util.function.Supplier;
class Qb17 {
    public static void main(String[] args) {
        Supplier<String> print=()->("Welcome");
        System.out.println(print.get());
    }
}
