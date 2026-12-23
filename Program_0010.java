
// 0010. Create a lambda expression to print each element of a list; accept the
// required values from the user and display the result.

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

public class Program_0010 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        Scanner sc = new Scanner(System.in);
        IO.print("No of elements : ");
        int len = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < len; i++) {
            list.add(Integer.parseInt(sc.nextLine()));
        }

        Consumer<Integer> c = (no) -> IO.print(no + "    ");
        list.forEach(c);

    }
}

/*
 *
 * No of elements : 5
 * 10
 * 20
 * 30
 * 40
 * 50
 * 10 20 30 40 50
 *
 */
