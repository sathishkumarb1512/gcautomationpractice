public class PracticeSumOfNumber {
    public static void main(String[] args) {
        int n=100;
        int sum=0;

        sum=n*(n+1)/2;
        System.out.println(sum);
/* Other way of writing this without using the above formula
        for (int i = 1; i <= 100; i++) {
        sum+=i; // Or sum=sum+i
        }
        System.out.println(sum);*/
    }
}
