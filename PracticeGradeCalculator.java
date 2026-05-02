import java.util.Scanner;

public class PracticeGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Mark 1: ");
        int m1 = input.nextInt();
        System.out.print("Enter Mark 2: ");
        int m2 = input.nextInt();
        System.out.print("Enter Mark 3: ");
        int m3 = input.nextInt();
        int avg = ((m1+m2+m3)/3);
        if(avg>=90 && avg<=100){
            System.out.println("Grade A " + avg);
        }else if(avg>=70 && avg<=89){
            System.out.println("Grade B " + avg);
        }else if(avg>=50 && avg<=69){
            System.out.println("Grade C " + avg);
        } else if (avg<50) {
            System.out.println("Grade F " + avg);
        }
        else{
            System.out.println("Please enter the Correct Marks");
        }
    }
}
