public class Claim {

    private int policyId;
    private String status;

    public Claim(int policyId) {
        this.policyId = policyId;
        this.status = "Pending";
    }

    public void approveClaim() {
        status = "Approved";
    }

    public void rejectClaim() {
        status = "Rejected";
    }

    public void display() {
        System.out.println("Policy ID: " + policyId + " | Claim Status: " + status);
    }
}