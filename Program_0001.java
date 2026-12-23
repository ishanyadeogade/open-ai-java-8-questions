
// 0001. Create a lambda expression to add two integers.

import java.util.function.BiFunction;

class Program_0001 {
    public static void main(String[] args) {
        BiFunction<Integer, Integer, Integer> bf = (num1, num2) -> num1 + num2;
        IO.println(bf.apply(10, 20));
    }
}
/*
 * 30
 */
