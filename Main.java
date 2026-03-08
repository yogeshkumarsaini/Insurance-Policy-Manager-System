import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin();
        PolicyManager manager = new PolicyManager();

        System.out.print("Username: ");
        String u = sc.nextLine();

        System.out.print("Password: ");
        String p = sc.nextLine();

        if(!admin.login(u,p)) {

            System.out.println("Invalid Login!");
            return;
        }

        System.out.println("Login Successful!");

        while(true) {

            System.out.println("\nInsurance Policy Manager");
            System.out.println("1 Add Customer");
            System.out.println("2 Add Policy");
            System.out.println("3 Show Customers");
            System.out.println("4 Claim Request");
            System.out.println("5 Show Claims");
            System.out.println("6 Sort Policies by Premium");
            System.out.println("7 Check Expired Policies");
            System.out.println("8 Exit");

            int ch = sc.nextInt();

            switch(ch) {

                case 1:

                    System.out.print("Customer ID: ");
                    int cid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    manager.addCustomer(new Customer(cid,name));
                    break;

                case 2:

                    System.out.print("Policy Name: ");
                    sc.nextLine();
                    String pname = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("Duration: ");
                    int dur = sc.nextInt();

                    System.out.print("Start Year: ");
                    int year = sc.nextInt();

                    Policy policy = new Policy(pname,age,dur,year);

                    manager.customers.get(0).addPolicy(policy);
                    break;

                case 3:
                    manager.showAllCustomers();
                    break;

                case 4:

                    System.out.print("Policy ID: ");
                    int pid = sc.nextInt();

                    manager.addClaim(pid);
                    break;

                case 5:
                    manager.showClaims();
                    break;

                case 6:
                    manager.sortPoliciesByPremium();
                    break;

                case 7:

                    System.out.print("Current Year: ");
                    int cy = sc.nextInt();

                    manager.checkExpiry(cy);
                    break;

                case 8:
                    System.exit(0);
            }
        }
    }
}