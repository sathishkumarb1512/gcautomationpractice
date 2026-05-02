import java.util.Scanner;

public class PracticeDigitCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a multiple digit number: ");
        int n = sc.nextInt();
        int digit;
        int oddtotal=0;
        int rem;
        while(n > 0){
            digit = n % 10;
            rem = n/10;
            n=rem;
            if(digit%2== 0){
                System.out.println("Even number: " + digit);
                continue;
            }if(digit==5){
                System.out.println("Entered Number has 5: " + digit);
                break;
            }else{
                oddtotal=oddtotal+digit;

            }

        }System.out.println("Odd number(s) total = " + oddtotal);

    }
}
