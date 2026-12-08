import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print F(n).

        int a = 0;
        int b = 1;
        
        if(n == 0) System.out.print(a);
        else if(n == 1) System.out.print(b);
        else{
            int c = 0;
            for(int i = 2; i <= n; i++){
                c = a + b;
                a = b;
                b = c;
            }
            System.out.print(c);
        }
        
    }
}
