
// 0009. Create a lambda expression to convert a string to uppercase; accept the required values from the user and display the result.

import java.util.Scanner;
import java.util.function.Function;

public class Program_0009 {
    public static void main(String[] args) {
        Function<String, String> f = (str) -> str.toUpperCase();

        Scanner sc = new Scanner(System.in);
        IO.print("Enter a string : ");
        String inputStr = sc.nextLine();

        IO.print(f.apply(inputStr));

    }
}

/*
 * 
 * Enter a string : isHAnya
 * ISHANYA
 */
