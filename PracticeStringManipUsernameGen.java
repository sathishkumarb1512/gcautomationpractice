import java.util.Scanner;

public class PracticeStringManipUsernameGen {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Full Name : ");
        String name = sc.nextLine();

        String rep = name.replace(" ", "_");
        String s1=rep.toLowerCase();

       // String s2= String.valueOf(s1.length());
        String s2=""+s1.length();
        String username = s1.concat(s2);

        System.out.println(username);
    }
}
