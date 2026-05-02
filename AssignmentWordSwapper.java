public class AssignmentWordSwapper {
    public static void main(String[] args) {
        String s1="I love Python. Python is great!";
        if(s1.contains("Python")) {
            String s2=s1.replace("Python", "Java");
            System.out.println(s1);
            System.out.println(s2);
        }
    }
}
