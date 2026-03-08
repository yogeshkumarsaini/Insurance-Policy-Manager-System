import java.io.Serializable;

public class Policy implements Serializable {

    private static int counter = 1000;

    private int policyId;
    private String policyName;
    private int age;
    private double premium;
    private int duration;
    private int startYear;

    public Policy(String policyName, int age, int duration, int startYear) {
        this.policyId = ++counter;
        this.policyName = policyName;
        this.age = age;
        this.duration = duration;
        this.startYear = startYear;
        this.premium = calculatePremium();
    }

    private double calculatePremium() {

        if(age < 25) return 5000;
        if(age < 40) return 7000;
        if(age < 60) return 10000;

        return 15000;
    }

    public int getPolicyId() {
        return policyId;
    }

    public double getPremium() {
        return premium;
    }

    public boolean isExpired(int currentYear) {
        return (startYear + duration) < currentYear;
    }

    public void display() {
        System.out.println(policyId + " | " + policyName + " | Age: " + age +
                " | Premium: " + premium + " | Duration: " + duration);
    }
}