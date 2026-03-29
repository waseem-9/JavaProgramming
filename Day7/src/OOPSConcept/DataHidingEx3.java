package OOPSConcept;

class Employees {
    private double salary;

    // getter
    public double getSalary() {
        return salary;
    }

    // setter with validation
    public void setSalary(double salary) {
        if (salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary!");
        }
    }
}

public class DataHidingEx3 {
	public static void main(String[] args) {
        Employees emp = new Employees();

        emp.setSalary(5000);  // ✅ valid
        System.out.println("Salary: " + emp.getSalary());

        emp.setSalary(-1000); // ❌ invalid
        System.out.println("Salary: " + emp.getSalary());
    }
}
