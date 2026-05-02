import java.util.Scanner;

public class PracticeMultiplicationTable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the table number: ");
        int num = sc.nextInt();
        for(int i = 1; i <= 10; i++){
            int res = i*num;

            if(i==5){
                continue;
            }if(res>=50){
                break;
            }
            System.out.println(i + "*" + num + "=" + res);
        }
    }
}
