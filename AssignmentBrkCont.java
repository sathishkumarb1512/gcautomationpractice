import java.util.Scanner;

public class AssignmentBrkCont {
    public static void main(String[] args) {
        /*Scanner inp = new Scanner(System.in);
        System.out.println("Enter a number between 1 and 20");
                int uinp = inp.nextInt();*/
        for(int i=1;i<=20;i++){
            if (i == 15) {
                //System.out.println("You have entered a number beyond the specified range" + i);
                break;
            }
            if(i%3==0 && i%5==0) {
                System.out.println("FizzBuzz");
                continue;
            }
                if (i % 3 == 0) {
                    System.out.println("Fizz");
                    continue;
                }
                if (i % 5 == 0) {
                    System.out.println("Buzz");
                    continue;
                }
                System.out.println(i);

        }
    }
}
