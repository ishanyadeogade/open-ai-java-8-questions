
// 0002. Create a lambda expression to check whether a number is even.

import java.util.function.Predicate;

public class Program_0002 {
    public static void main(String[] args) {
        Predicate<Integer> p = (no) -> no % 2 == 0;
        IO.println(p.test(41));
    }
}

/*
 * true
 */
