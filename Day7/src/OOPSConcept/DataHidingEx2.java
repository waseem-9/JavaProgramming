package OOPSConcept;
class Employee {
    private double salary;  // hidden variable

    // simple setter (no validation)
    public void setSalary(double salary) {
        this.salary = salary;   // directly assigning
    }

    public double getSalary() {
        return salary;  // getter
    }
}

public class DataHidingEx2 {
	public static void main(String[] args) {
        Employee emp = new Employee();

        emp.setSalary(5000);    // sets salary
        System.out.println("Salary: " + emp.getSalary());

        emp.setSalary(-2000);   // ❌ negative salary but still accepted
        System.out.println("Salary: " + emp.getSalary());
    }
}
//Warning This method is Wrong in Real World Logic !!
//⚠️ Problem → A negative salary got stored, which is wrong in real-world logic. 
//I will Explain You These Standard validation in DataHIding Example Three.look for Example3 .