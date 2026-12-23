
// 0008. Create a lambda expression to find the larger of two numbers; accept
// the required values from the user and display the result.
import java.util.Scanner;
import java.util.function.BiFunction;

public class Program_0008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IO.print("Enter the num1 : ");
        int num1 = sc.nextInt();

        IO.print("Enter the num2 : ");
        int num2 = sc.nextInt();

        BiFunction<Integer, Integer, Integer> bf = (n1, n2) -> n1 > n2 ? n1 : n2;
        IO.print(bf.apply(num1, num2));

    }
}

/*
 * Enter the num1 : 30
 * Enter the num2 : 40
 * 40
 */
