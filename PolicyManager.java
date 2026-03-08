import java.util.*;

public class PolicyManager {

    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Claim> claims = new ArrayList<>();

    public void addCustomer(Customer c) {
        customers.add(c);
    }

    public void sortPoliciesByPremium() {

        for(Customer c : customers) {

            Collections.sort(c.getPolicies(),
                    Comparator.comparingDouble(Policy::getPremium));
        }

        System.out.println("Policies sorted by premium.");
    }

    public void showAllCustomers() {

        for(Customer c : customers)
            c.display();
    }

    public void addClaim(int policyId) {

        Claim claim = new Claim(policyId);
        claims.add(claim);

        System.out.println("Claim request submitted.");
    }

    public void showClaims() {

        for(Claim c : claims)
            c.display();
    }

    public void checkExpiry(int year) {

        for(Customer c : customers) {

            for(Policy p : c.getPolicies()) {

                if(p.isExpired(year)) {

                    System.out.println("⚠ Policy Expired:");
                    p.display();
                }
            }
        }
    }
}