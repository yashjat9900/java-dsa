public class Demo11 {
    public static void main (String [] args){
        int i,j,n=7;
        for(i=0;i<n;i++) {
            for(j=0;j<n;j++) {
                if(i==j||i+j==n) {
                    System.out.print("*");
                } 
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
