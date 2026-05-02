import java.util.Scanner;

public class PracticeExceptionHandling {
    public static void main(String[] args) {
        /*int a=8;
        int b=0;
        try {
            int c = a / b;
            System.out.println(c);
        } catch (Exception e) {
            System.out.println("Error");
        }
        System.out.println("Done");*/
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number 1: ");
        int n1 = sc.nextInt();
        System.out.println("Enter Number 2: ");
        int n2 = sc.nextInt();
        try{
            int n3=n1/n2;
            System.out.println("Division of "+n1+" and "+n2+" is: "+n3);
        } catch (Exception e) {
            System.out.println("Error: Cannot divide by zero!");
        }
            System.out.println("==============================");
    }
}
