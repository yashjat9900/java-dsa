import java.util.Scanner;
public class Demo5 {
    static void add(int a, double b,String msg) {
        double c= a+b;
        msg = "Hello";
        System.out.println("ans:" +c);
    }
    public static void main (String[] args) {
        Scanner sc = new Scanner (System.in);
        int a = 10;
        double b = 20.0;
        String msg = new String("hi");   
        // CallByValue c = new CallByValue();
        add(a,b,msg);
        System.out.println("a:" +a);
        System.out.println("b:" +b);
    }
}
