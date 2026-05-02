import java.util.Scanner;

public class AssignmentStrFuncPANvalidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Enter your pan");
        String pan = sc.nextLine();
        char chname = name.charAt(0);
        char chpan = pan.charAt(4);
        if (chname == chpan) {
            System.out.println("Valid PAN");
            System.out.println(name.indexOf(chname));
            System.out.println(pan.indexOf(chpan));
            System.out.println(name.lastIndexOf(chname));
        } else {
            System.out.println("Invalid PAN");
        }
    }
}
