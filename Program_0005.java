
// 0005. Create a lambda expression to print each element of a list.

import java.util.List;
import java.util.function.Consumer;

public class Program_0005 {
    public static void main(String[] args) {
        Consumer<Integer> c = (no) -> IO.println(no);
        List.of(10, 20, 30, 40, 50).forEach(c);
    }
}

/*
 * 10
 * 20
 * 30
 * 40
 * 50
 */
