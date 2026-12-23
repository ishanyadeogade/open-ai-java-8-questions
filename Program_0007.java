
// 0007. Create a lambda expression to check whether a number is even; accept the required values from the user and display the result.

import java.util.Scanner;
import java.util.function.Predicate;

public class Program_0007 {
    public static void main(String[] args) {
        IO.print("Enter a number : ");
        int num = (new Scanner(System.in)).nextInt();
        Predicate<Integer> p = (n) -> n % 2 == 0;

        if (p.test(num))
            IO.println("Number is Even");
        else
            IO.println("Number is Odd");
    }
}

/*
 * Enter a number : 0
 * Number is Even
 * 
 */
