import java.util.Scanner;

public class PracticeFactorialFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num=0;

        for(int i=1;i<=5;i++) {
            System.out.print("Enter a number: " + i + ": ");
            num = input.nextInt();
            if (num < 0) continue;
            if (num > 10) break;
            int fact = 1;
            for (int j = 1; j <= num; j++) {

                fact = fact * j;

            }
            System.out.println("Factorial of " + num + " is " + fact);
        }
        }
    }
