import java.util.Scanner;

public class PracticeExceptionAge {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your age: ");
        try{
            int age = input.nextInt();
            System.out.println("Entered Age is "+age);
        }catch(Exception e){
            System.out.println("Error: Please enter a valid number!");
        }
    }
}
