import java.util.Scanner;

public class EmployeeTest {
    static class Employee {
        private String firstName;
        private String lastName;
        private double monthlySalary;

        public Employee(String firstName, String lastName, double monthlySalary) {
            this.firstName = firstName;
            this.lastName = lastName;
            if (monthlySalary > 0)
                this.monthlySalary = monthlySalary;
            else
                this.monthlySalary = 0.0;
        }

        public void setFirstName(String firstName) {
            this.firstName = firstName;
        }

        public void setLastName(String lastName) {
            this.lastName = lastName;
        }

        public void setMonthlySalary(double monthlySalary) {
            if (monthlySalary > 0)
                this.monthlySalary = monthlySalary;
        }

        public String getFirstName() {
            return firstName;
        }
        public String getLastName() {
            return lastName;
        }
        public double getMonthlySalary() {
            return monthlySalary;
        }
        public double getYearlySalary() {
            return monthlySalary * 12;
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        System.out.println("Enter details for Employee 1:");
        System.out.print("First Name: ");
        String f1 = input.nextLine();

        System.out.print("Last Name: ");
        String l1 = input.nextLine();
        System.out.print("Monthly Salary: ");
        double s1 = input.nextDouble();
        input.nextLine();

        Employee emp1 = new Employee(f1, l1, s1);
        System.out.println("\nEnter details for Employee 2:");
        System.out.print("First Name: ");
        String f2 = input.nextLine();

        System.out.print("Last Name: ");
        String l2 = input.nextLine();
        System.out.print("Monthly Salary: ");
        double s2 = input.nextDouble();

        Employee emp2 = new Employee(f2, l2, s2);
        System.out.println("\nYearly Salaries:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName()
                + ": R" + emp1.getYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName()
                + ": R" + emp2.getYearlySalary());


        emp1.setMonthlySalary(emp1.getMonthlySalary() * 1.10);
        emp2.setMonthlySalary(emp2.getMonthlySalary() * 1.10);
        System.out.println("\nAfter 10% Raise:");
        System.out.println(emp1.getFirstName() + " " + emp1.getLastName()
                + ": R" + emp1.getYearlySalary());
        System.out.println(emp2.getFirstName() + " " + emp2.getLastName()
                + ": R" + emp2.getYearlySalary());

        input.close();
    }
}