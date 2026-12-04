import java.util.Scanner;
public class Controller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Resto r = new Resto();
        UserService us = new UserService();
        AdminService as = new AdminService();
        us.addUser();
        r.add1();
        System.out.println("      WELCOME TO ZOMATO APP     ");
        while (true) {
            System.out.println("1. Login as User");
            System.out.println("2. Login as Admin");
            System.out.println("3. Exit");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    while (true) {
                        System.out.println("1. Login");
                        System.out.println("2. Register");
                        System.out.println("3. Previous Menu");
                        int userChoice = sc.nextInt();
                        switch (userChoice) {
                            case 1:
                            us.login();
                             break;
                         case 2:
                      us.register();
                              break;
                            case 3:
                            break;
                            default:
                                System.out.println("Invalid Choice!");
                        }
                        if (userChoice == 3) {
                            break;
                        }
                    }
                    break;
                case 2:
                    while (true) {
                        System.out.println("1. Login");
                        System.out.println("2. Register");
                        System.out.println("3. Previous Menu");
                        int adminChoice = sc.nextInt();
                        switch (adminChoice) {
                        case 1:
                            as.login();
                        break;
                        case 2:
                      as.register();
                    break;
                case 3:
                     break;
                            default:
                                System.out.println("Invalid Choice!");
                        }
                        if (adminChoice == 3) {
                            break;
                        }
                    }
                    break;

                case 3:
                    System.out.println("\nThank You For Using Zomato App!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        }
    }
}
