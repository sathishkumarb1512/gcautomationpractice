import java.util.Scanner;

public class AssignmentEmtSpaceChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String: ");
        String sentence = sc.nextLine();
       if(sentence.isEmpty() || sentence.isBlank()){
           System.out.println("You have entered an empty/blank string.");
       }else {
           System.out.println("Before Trimming:"+sentence);
           System.out.println("After Trimming:"+sentence.trim());
       }
    }
}
