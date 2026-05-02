import java.util.Scanner;

public class PracticeStringManipInitialExtract {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your first name:");
        String fname = sc.nextLine();
        System.out.println("Enter your last name:");
        String lname = sc.nextLine();
        fname = fname.toUpperCase();
        lname = lname.toUpperCase();
        String s1 = String.valueOf(fname.charAt(0));
        String s2 = String.valueOf(lname.charAt(0));
        String s3 = s1.concat("."+s2);
        System.out.println(s3);
    }
}
