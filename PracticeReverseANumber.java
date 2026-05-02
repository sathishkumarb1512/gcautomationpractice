import java.util.Scanner;

public class PracticeReverseANumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a Multiple digit Number: ");
        int num = input.nextInt();
        int quo=0;
        int rev=0;
        while(num>0){
            quo = num%10;
            num=num/10;

            if(quo==0){
                continue;
            }
            rev=(rev*10)+quo;
            System.out.println(quo);

        }
        System.out.println(rev);
    }
}
