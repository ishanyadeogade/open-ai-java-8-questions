import java.util.function.BiFunction;

public class Program_0003 {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> bf = (num1, num2) -> num1 > num2 ? num1 : num2;

        IO.println(bf.apply(10, 20));

    }
}
