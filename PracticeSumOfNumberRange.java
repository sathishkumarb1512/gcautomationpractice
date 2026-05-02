import java.util.Scanner;

public class PracticeSumOfNumberRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the range of numbers: ");
        int n = sc.nextInt();
        int sum=0;

        sum=n*(n+1)/2;
        System.out.println(sum);

        /*Other way to write the program without using formula
        for(int i=1;i<=n;i++){
            sum+=i;

        }
        System.out.println(sum);*/
    }
}
