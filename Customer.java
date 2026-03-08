import java.io.Serializable;
import java.util.ArrayList;

public class Customer implements Serializable {

    private int customerId;
    private String name;
    private ArrayList<Policy> policies = new ArrayList<>();

    public Customer(int customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public void addPolicy(Policy p) {
        policies.add(p);
    }

    public String getName() {
        return name;
    }

    public ArrayList<Policy> getPolicies() {
        return policies;
    }

    public void display() {

        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + name);

        for(Policy p : policies)
            p.display();
    }
}