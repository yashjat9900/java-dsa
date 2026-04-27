public class Demo8 {
    public class recu(int a) {
        if (a<5) {
            System.err.println(a);
            a++;
            recu(a);
        }
    }
    public static void main(String[] args) {
        
        recu(a);
    }
}
