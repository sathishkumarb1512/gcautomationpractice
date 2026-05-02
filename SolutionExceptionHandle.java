import java.util.*;

public class SolutionExceptionHandle {

        public static void main(String[] args) {
            /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
                int z=0;
                int y=0;
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter Number 1: ");
            try{
                 z = sc.nextInt();
            }catch(InputMismatchException e){
                System.out.println(e);
                return;
            }
                System.out.println("Enter Number 2: ");
            try{
                 y = sc.nextInt();
            }catch(InputMismatchException e){
                System.out.println(e);
                return;
            }
            try{
                int x=z/y;
                System.out.println(x);
            }catch(ArithmeticException e){
            System.out.println(e);
            }
        }
    }

