import java.util.Scanner;

public class PracticeTableAndRange {
    public static void main(String[] args) {
        int table;
        int range;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the table number");
        table = sc.nextInt();
        System.out.println("Enter the range number");
        range = sc.nextInt();
        for (int i = 1; i <= range; i++) {
            int product = i*table;
            System.out.println(i+" * "+table +" = "+product);

        }
    }
}
