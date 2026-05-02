import java.util.Scanner;

public class AssignmentDomainExtractor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your email address: ");
        String email = sc.nextLine();
        int ind =email.indexOf("@");
        String domain = email.substring(ind);
        //System.out.println(ind);
        System.out.println("Domain: " + domain);
    }
}
