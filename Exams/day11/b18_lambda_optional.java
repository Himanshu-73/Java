package Exams.day11;
import java.util.function.Supplier;
class Qb18 {
    public static void main(String[] args) {
        Supplier<String> user=()->("Default");
        System.out.println(user.get());
    }
}
