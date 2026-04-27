import java.util.Scanner;

public class Demo6 {
    static void password(String pass) {
        if (pass.length() > 8) {

            boolean hasUpper = false;
            boolean hasLower = false;
            boolean hasDigit = false;
            boolean hasUnderscore = false;
            boolean hasSpecial = false;

            for (char ch : pass.toCharArray()) {
                if (Character.isUpperCase(ch)) {
                    hasUpper = true;
                } else if (Character.isLowerCase(ch)) {
                    hasLower = true;
                } else if (Character.isDigit(ch)) {
                    hasDigit = true;
                } else if (ch == '_') {
                    hasUnderscore = true;
                } else {
                    hasSpecial = true;
                }
            }

            if (hasUpper && hasLower && hasDigit && hasUnderscore && hasSpecial) {
                System.out.println("Shai hai bhut strong");
            } else {
                System.out.println("bhut weak password banaya hai");
                
                if (!hasUpper) System.out.println("Add uppercase letter");
                if (!hasLower) System.out.println("Add lowercase letter");
                if (!hasDigit) System.out.println("Add digit");
                if (!hasUnderscore) System.out.println("Add underscore");
                if (!hasSpecial) System.out.println("Add special character");
            }

        } else {
            System.err.println("Increase your password length");
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter your Password");
        String pass = s.nextLine();
        password(pass);
    }
}