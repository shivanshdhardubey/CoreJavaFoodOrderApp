
import java.util.ArrayList;
import java.util.Scanner;

public class AdminService {
    Scanner sc = new Scanner(System.in);
    Resto r = new Resto();
    static ArrayList<Admin> list = new ArrayList<>();
    public void login() {
        System.out.println("Enter your Id:");
        int uid = sc.nextInt();
        System.out.println("Enter Your Phone:");
        long uphone = sc.nextLong();
        boolean found = false;
        for (Admin u : list) {
            if (uid == u.id && uphone == u.phone) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Login Successful");
            while (true) {
                System.out.println("1. Add Item");
                System.out.println("2. Remove Item");
                System.out.println("3. Display Item");
                System.out.println("4. Back to Main Menu");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                       // r.addItem();
                        break;
                    case 2:
                       // r.removeItem();
                        break;
                    case 3:
                       // r.displayItem();
                        break;
                    case 4:
                        System.out.println("Returning to Main Menu...");
                        return;
                    default:
                        System.out.println("Invalid Choice");
                }
            }
        } else {
            System.out.println("Invalid Admin");
        }
    }
    public void register() {
        System.out.println("Enter your id:");
        int uid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Your Name:");
        String uname = sc.nextLine();
        System.out.println("Enter your Phone:");
        long uphone = sc.nextLong();
        list.add(new Admin(uid, uname, uphone));
        System.out.println("Registered Successfully");
    }
}
