import java.util.Scanner;
public class Demo2 {
    public static void main(String[] args) {
        Scanner scc = new Scanner(System.in);
        System.out.println("Hello sir! Welcome to Heaven Parking");
        System.out.println("Enter the time in 24 hour formate you entered in parking parking");
        double x = scc.nextDouble();
        System.out.println("Enter the time in 24 hour formate you exit in parking parking");
        double y = scc.nextDouble();

        double totaltime = y-x;
        System.out.println("Sir you spent " + totaltime);
        double bill;
        if(totaltime<=2) {
            bill = (totaltime*100);
        }
        else if (totaltime <= 5) {
            bill = (2*100) + (totaltime-2)*50;
        }
        else {
            bill = 2*100 +3*50 + (totaltime-5)*25;
        }
        System.out.println("You nedd to pay :"+ bill);
        
    }
}
