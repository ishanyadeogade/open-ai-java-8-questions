
// 0006. Create a lambda expression to add two integers; accept the required
// values from the user and display the result.

import java.util.Scanner;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Program_0006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IO.print("Enter num1 : ");
        int num1 = sc.nextInt();
        sc.nextLine();
        IO.print("Enter num2 : ");
        int num2 = sc.nextInt();
        sc.nextLine();

        BiFunction<Integer, Integer, Integer> bf = (n1, n2) -> n1 + n2;
        IO.print(bf.apply(num1, num2));
    }
}

/*
 *
 * Enter num1 : 12
 * Enter num2 : 13
 * 25
 */
