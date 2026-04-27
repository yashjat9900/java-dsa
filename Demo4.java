import java.util.Scanner;
public class Demo4 {
    public static void main(String[] args) {
        Scanner scc = new Scanner(System.in);
        System.out.println("Enter your speed ");
        int n = scc.nextInt();
        int fine;
        if(n>80) {
            if(n>100) {
                System.err.println("repeated ?");
                char x = scc.next().charAt(0);
                if(x=='Y' ||x=='y') {
                System.err.println("pay " + (1000*2));
                }
            }
            else {
                System.err.println("repeated ?");
                char x = scc.next().charAt(0);
                if(x=='Y' ||x=='y') {
                System.err.println("pay " + (500*2));
                System.err.println("pay 500");
            }
        }
    }
        else {
            System.err.println("good boy");
        }
    }
}