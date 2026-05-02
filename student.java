public class student {

    public static void main(String[] args){
        int mark1;
        int mark2;
        int mark3;
        student s1=new student();
        //int tot = student.sum(30,50,40);
        System.out.println(student.sum(30,50,40));
        System.out.println(s1.avg(30,50,40));
    }
    public static int sum(int a,int b, int c){
        //int total=a+b+c;
        return a+b+c;
    }
    public float avg(int a, int b, int c){

        return ((float) (a + b + c) /3);
    }
}
