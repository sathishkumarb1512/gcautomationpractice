public class PracticeEvenOddFilter {
    public static void main(String[] args){
        for(int i=1; i<=20;i++){
            if(i==14){
                System.out.println("Loop reached " + i +" exiting the loop");
                break;
            }
            if(i%2!=0){
                continue;
            } else {
                System.out.println(i);

            }
        }
    }
}
