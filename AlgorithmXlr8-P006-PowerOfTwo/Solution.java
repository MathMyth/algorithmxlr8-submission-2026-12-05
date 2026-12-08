import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        // Write your solution here.
        // Print "true" if n is a power of two, otherwise print "false".

        if(n <= 0) System.out.print("false");
        else{
            int bitCount = 0;
            while(n > 0){
                if((n & 1l) == 1l){
                    bitCount++;
                    if(bitCount > 1){
                        System.out.print("false");
                        return;
                    }
                }
                n >>= 1;
            }
            System.out.print("true");
        }
    }
}
