import java.util.Scanner;

public class Assignment2FactorialCalc {
    public static void main(String[] args){
        //Factorial of n = n*(n-1)*(n-2)...
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the factorial number:");
        int a=sc.nextInt();
        int fact=1;

        for(int i=1;i<=a;i++){
            fact=fact*i;

        }
            System.out.println(fact);
    }
}
