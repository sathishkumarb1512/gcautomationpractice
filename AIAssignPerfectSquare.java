import java.util.Scanner;

public class AIAssignPerfectSquare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number to find perfect square: ");
        int n = input.nextInt();
        for (int i = 1; i*i <= n; i++) {
            if (i * i == n) {
                System.out.println(n + " is a perfect square");
                System.out.println("Square root is " + i);

            } else if (i*i!=n) {
                System.out.println(i + " is not a perfect square");
            }

        }

        }
    }

