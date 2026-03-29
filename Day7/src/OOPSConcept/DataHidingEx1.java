package OOPSConcept;

class Student {
    // private variable (hidden)
    private String name;

    // getter
    public String getName() {
        return name;
    }

    // setter
    public void setName(String name) {
        this.name = name;
    }
}


public class DataHidingEx1 {
	public static void main(String[] args) {
        Student s = new Student();

        // s.name = "Rahul";  // ❌ Not allowed (private)

        s.setName("Rahul");   // ✅ Controlled access
        System.out.println("Student Name: " + s.getName());
    }
}