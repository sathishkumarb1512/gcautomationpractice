public class nestifexample {
    public static void main(String[] args)
    {
        int m1=55;
        int m2=50;
// Nested If Else
//Truth Table -> m1 m2 - P, m1 P & M2 F, m1 F & M2 P, m1 m2 F
        if(m1>=40) {

            if (m2 >= 40) {
                System.out.println("M1 & M2 Pass");
            } else {
                System.out.println("M2 Fail");
            }
        }
        else {

            if(m2>=40){
                System.out.println("M1 Fail & M2 Pass");
        }else {
                System.out.println("M1 & M2 Fail");

            }

        }
// Else if ladder
        if(m1>=40 && m2>=40) {
            System.out.println("Both M1 & M2 Pass");
        }
        else if(m1<=40 && m2>=40)
        {
                System.out.println("M1 Fail and M2 Pass");
            }
        else if(m1>=40 && m2<=40)
        {
                System.out.println("M1 Pass and M2 Fail");
            }
        else {
            System.out.println("M1 and M2 Fail");
        }
    }
}
