public class PracticeSumOfOddNum {
    public static void main(String[] args) {
        int sum=0;
        int n=0;
        int add=0;
//Sum of Odd numbers from 1-50 using For Loop & stop when sum reaches 100.
       for(int i=1;i<=50;i++){
            if (i % 2 == 0) {
                continue;
            }
            if(i%2>0){
                sum=sum+i;
            }
            if(sum>100){
                break;
            }
        }
        System.out.println(sum);
//Sum of Odd numbers from 1-50 using While Loop & stop when sum reaches 100.
        while(n<=50){
            n+=1;
            if(n%2==0)continue;
            if(add>=100)break;
            add+=n;
        }
        System.out.println(add);
    }
}
