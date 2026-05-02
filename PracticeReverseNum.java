import java.util.Scanner;

public class PracticeReverseNum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a multiple digit number");
        int n=sc.nextInt();
        int quotient;
        int reversed=0;
        while(n>0){
            quotient=n%10;
            n=n/10;
            reversed=reversed*10+quotient;
        }
        System.out.println(reversed);
    }
}
