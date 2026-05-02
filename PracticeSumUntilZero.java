import java.util.Scanner;

public class PracticeSumUntilZero {
    public static void main(String[] args) {
        int num=2;
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        while (num != 0) {
            System.out.print("Enter a number: ");
            num = sc.nextInt();
            if (num < 0) {
                continue;
            } else {
                sum = sum + num;
            }

        }
        System.out.println(sum);
    }
}
