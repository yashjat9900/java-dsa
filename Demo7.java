
import java.util.Scanner;

public class Demo7 {
    public static void main(String[] args) {
        Scanner ss = new Scanner(System.in);
        int i,n,a=0,b=1,next;
        System.err.println("Enter a num");
        n= ss.nextInt();
        
        for (i = 1;i<=n;i++) {
            System.err.println(" "+a);
            next = a + b;
            a = b;
            b = next;

        }
    }
}
