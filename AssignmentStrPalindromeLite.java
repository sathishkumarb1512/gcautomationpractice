import java.util.Scanner;

public class AssignmentStrPalindromeLite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();
        str = str.toLowerCase();
        int len = str.length();
        boolean pal = true;
        for(int i = 0; i < len/2; i++){
            if (str.charAt(i) != str.charAt(len-1-i)){
                //System.out.println("Not a palindrome");
                pal = false;
                break;
            }
        }
        if(pal)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}
