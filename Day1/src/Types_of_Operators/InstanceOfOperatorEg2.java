package Types_of_Operators;

// Base class
class User {
    String name;

    public User(String name) {
        this.name = name;
    }
}

// Admin class (child of User)
class Admin extends User {
    public Admin(String name) {
        super(name);
    }

    void manageUsers() {
        System.out.println(name + " is managing users.");
    }
}

// Customer class (child of User)
class Customer extends User {
    public Customer(String name) {
        super(name);
    }

    void placeOrders() {
        System.out.println(name + " is placing orders.");
    }
}

public class InstanceOfOperatorEg2 {
    public static void main(String[] args) {
        User u1 = new Admin("Alice");
        User u2 = new Customer("Bob");

        if (u1 instanceof Admin) {
            Admin admin = (Admin) u1;   // Safe cast
            admin.manageUsers();
        }

        if (u2 instanceof Customer) {
            Customer cust = (Customer) u2;  // Safe cast
            cust.placeOrders();
        }
    }
}
