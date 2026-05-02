public class Assignment1FizzBuzz {
    public static void main(String[] args){
        for(int i=1;i<=50;i++)
        {
            if((i%3==0)&&(i%5==0))
            {
                System.out.println("Jackpot");
            }else if((i%3>0)&&(i%5==0))
            {
                System.out.println("HighFive");
            }else if((i%3==0)&&(i%5>0))
            {
                System.out.println("Triple");
            }
            else{
                System.out.println(i);
            }
        }
    }
}
