public class PracticeStringFunc {
    public static void main(String[] args){
// String Search Methonds
     /*   String s=" ";
        String s1="Hello World";
        if(s1.contains(s)){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
        if(s1.startsWith("HelloWorld")){
            System.out.println("Pass");
        }else {
            System.out.println("Fail");
        }
        if(s1.endsWith(" World")){
            System.out.println("Pass");
        }else {
            System.out.println("Fail");
        }
        System.out.println(s1.indexOf("l"));
        System.out.println(s1.lastIndexOf("l"));

        String name="Sathish";
        String pan="ABCDS0099R";
        char ch=name.charAt(0);
        char ch1=pan.charAt(4);
        if(ch==ch1){
            System.out.println("Valid PAN");
        }else{
            System.out.println("Invalid PAN");
        }*/
//String Comparison Methods
        String s2="Sathish";
        String s3="sathish";
        String s4=" ";
        if(s2.equals(s3)){
            System.out.println("True - Case Sensitive");
        }else{
            System.out.println("False");
        }
        if(s2.equalsIgnoreCase(s3)){
            System.out.println("True Ignores Case");
        }else{
            System.out.println("False regardless of Case");
        }
        System.out.println(s2.compareTo(s2)); //Not Case Sensitive
        if(s4.isEmpty()){
            System.out.println("String is Empty, only empty space is there");
        }else{
            System.out.println("String is not Empty");
        }
        if(s4.isBlank()){
            System.out.println("String is Blank");
        }else{
            System.out.println("String is not Blank or has empty spaces");
        }
// String Transformation
        System.out.println(s3.substring(2));
        System.out.println(s4.replace(s4,s3));
        String s5="Test Automation is interesting. Automation helps to speedup";
        s5.replaceFirst("Test","test");
        String s6=" Automation ";
        String s7=s6.trim();
        System.out.println(s7);
        System.out.println(s5.toLowerCase());
        System.out.println(s5.toUpperCase());
        System.out.println(s2.concat(s3));
        System.out.println("*".repeat(s5.length()));


    }
}
