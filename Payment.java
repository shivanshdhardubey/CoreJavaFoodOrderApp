
import java.util.Scanner;
public class Payment {
    Scanner sc = new Scanner(System.in);
    private double totalBalance = 5000;
    public boolean payment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Payment Amount!");
            return false;
        }
        System.out.println("\n========== ZOMATO PAYMENT ==========");
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. UPI");
        System.out.println("2. Debit Card");
        System.out.println("3. Credit Card");
        System.out.println("4. Cash on Delivery");
        int choice = sc.nextInt();
        sc.nextLine();
        String method = "";
        switch (choice) {

            case 1:
                method = "UPI";
                System.out.println("Enter UPI ID:");
                String upi = sc.nextLine();
                for(User up:UserService.list){
              if(upi.equals(up.up)){
               totalBalance -= amount;
                }
               else{
                  System.out.println("Invalid UPI ID!");
                   return false;
                }}
                break;

            case 2:
                method = "Debit Card";
                System.out.println("Enter Your Cvv:");
                int cvv=sc.nextInt();
                sc.nextLine();
                for(User up:UserService.list){
                 if(cvv==up.dc.cvv){
                 	totalBalance -= amount;
                  }
                   else{
                       System.out.println("Invalid CVV!");
                       return false;
                    }}
                break;

            case 3:
                method = "Credit Card";
                System.out.println("Enter Pin of CreaditCard:");
                int pin=sc.nextInt();
                sc.nextLine();
                for(User up:UserService.list){
                    if(pin==up.cc.pin){
                    	totalBalance -= amount;
                    }
                   else{
                       System.out.println("Invalid Pin!");
                       return false;
                    }}
                break;
            case 4:
                method = "Cash On Delivery";
                break;
            default:
                System.out.println("Invalid Payment Option!");
                return false;
        }
        if (choice != 4) {
            if (amount > totalBalance) {
                System.out.println("Payment Failed!");
                System.out.println("Insufficient Balance!");
                return false;
            }
            totalBalance -= amount;
        }
        System.out.println("\n========== PAYMENT RECEIPT ==========");
        System.out.println("Payment Method: " + method);
        System.out.println("Amount Paid: Rs. " + amount);
        System.out.println("Payment Status: SUCCESS");
        System.out.println("Remaining Demo Balance: Rs. " + totalBalance);
        System.out.println("=====================================");
        return true;
    }
    public double getBalance() {
        return totalBalance;
    }
}
