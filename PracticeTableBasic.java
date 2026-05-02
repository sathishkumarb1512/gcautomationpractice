import java.util.Scanner;

public class PracticeTableBasic {
    public static void main(String[] args) {
        int table;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the table number");
        table = sc.nextInt();
        for(int i=1;i<=10;i++){
            System.out.println(i+" * "+table+" = "+i*table);
        }
    }
}
