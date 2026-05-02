import java.util.Scanner;

public class AssignmentCharacterSwapper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 5 letter word: ");
        String s1=sc.nextLine();
        String s2=" "+s1.charAt(0);
        String s3=" "+s1.charAt(s1.length()-1);
        //System.out.println(s2 + s3);
        String s4=" "+s1.substring(1,s1.length()-1);
        String s5=s3+s4+s2;
        s5=s5.replace(" ","");
        System.out.println(s5);
    }
}
