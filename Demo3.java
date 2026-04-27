import java.util.Scanner;
public class Demo3 {
    public static void main(String[] args) {
        Scanner ssc = new Scanner(System.in);
        int units;
        System.err.println("Enter your units");
        units = ssc.nextInt();
        double bill = 50;
        if (bill<100) {
            bill += units*1.5;
        }
        else if (units <200 ) {
            bill+= 100*1.5 + 100*3.5 + (units-200)*5;
        }

        if(bill>2000) {
            bill = bill * 1.1;
        }
        System.out.println("Total bill " + bill);
        ssc.close();
    }
}
