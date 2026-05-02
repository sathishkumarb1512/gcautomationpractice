import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
        int a=5;
        int b=5;
        int add=(a+b);

        System.out.println(add);

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number");
        int N = sc.nextInt();
        sc.skip("(\r\n|[\n\r\u2028\u2029\u0085])?");
        if(N%2==0) {
            if (N < 5) {
                System.err.println("Not Weird");
            }
            if (N >= 6 && N <= 20) {
                System.out.println("Weird");
            }
            if (N > 20) {
                System.out.println("Not Weird");
            }
        }
            else{
                System.out.println("Weird");
            }

        sc.close();
    }
}

