public class AIAssignEmployeeSal extends AIAssignEmployee{
    public void AIAssignEmployee(String name) {
        this.name = name;
        System.out.println("Employee Salary Details: ");
        System.out.println("Name: " + name);
        System.out.println("Salary: Not Assigned");
    }

    public void AIAssignEmployee(String name, int salary) {
        this.name = name;
        this.salary = salary;
        System.out.println("Employee Salary Details: ");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

}

