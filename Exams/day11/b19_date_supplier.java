package Exams.day11;
import java.util.function.Supplier;
//Generate curent date using supplier
class Qb19 {
    public static void main(String[] args) {
        Supplier<String> currentDate=()->java.time.LocalDate.now().toString();
        System.out.println(currentDate.get());
    }
}
