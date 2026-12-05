import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String coordinates = sc.next();

        // Write your solution here.
        // Print "White" or "Black".
        char col = coordinates.charAt(0);
        char row = coordinates.charAt(1);

        System.out.print((col + row) % 2 == 0 ? "Black" : "White");
    }
}
