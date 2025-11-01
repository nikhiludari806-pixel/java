package programs;

class Employee {
    String name;
    int id;
    double basicsalary;

    Employee(String name, int id, double basicsalary) {
        this.name = name;
        this.id = id;
        this.basicsalary = basicsalary;
    }

    void calculateGrossSalary() {
        double hra = 0.1 * basicsalary;  
        double da = 0.5 * basicsalary;   
        double gross = basicsalary + hra + da;

        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Gross Salary: " + gross);
    }
}

public class EmployeeSalaryCalculation {
    public static void main(String[] args) {
        Employee e1 = new Employee("John", 45, 800000.0);
        e1.calculateGrossSalary();
    }
}
