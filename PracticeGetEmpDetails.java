import java.util.Scanner;

public class PracticeGetEmpDetails {
    public static void main(String[] args) {
        PracticeNewEmployee emp = new PracticeNewEmployee();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Name: ");
        emp.name = input.nextLine();
        System.out.print("Enter Address: ");
        emp.address = input.nextLine();
        System.out.print("Enter Mobile Number: ");
        emp.mobile = input.nextLine();
        System.out.print("Enter PAN Number:");
        emp.pan = input.nextLine();
        System.out.print("Enter AADHAR Number:");
        emp.aadhar = input.nextLine();

        System.out.println(emp.name + " " + emp.address + " " + emp.mobile + " " + emp.pan + " " + emp.aadhar);
    }
}
