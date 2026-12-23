
// 0004. Create a lambda expression to convert a string to uppercase.

import java.util.function.Function;

public class Program_0004 {
    public static void main(String[] args) {

        Function<String, String> f = (str) -> str.toUpperCase();
        IO.println(f.apply("isHanya"));
    }
}

// ISHANYA
