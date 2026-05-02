public class AIAssignStudentInfo extends AIAssignStudent {
    int stuid;

    public void AIAssignStudent(String stuname,int stuage,String course, int stuid) {

        this.stuname = stuname;
        this.stuage = stuage;
        this.course = course;
        this.stuid = stuid;
    }
         void displayDetails(){
            System.out.println("Student Name: "+this.stuname);
            System.out.println("Student Age: "+this.stuage);
            System.out.println("Student Course: "+this.course);
        }
    }

