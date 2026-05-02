import java.util.Scanner;

public class PracticeCountPostvUntNeg {
    public static void main(String[] args) {
        int count=0;
        Scanner sc=new Scanner(System.in);

        for(int i=1;i<=10;i++){
            System.out.println("Enter the number" + i);
            int n=sc.nextInt();

            if(n==0){
                continue;
            }
            if(n<0){
                break;
            }else {
                 count = count + 1;
            }
        }
        System.out.println(count);
    }
}
