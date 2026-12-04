
import java.util.ArrayList;
import java.util.Scanner;
public class UserService {
            Scanner sc=new Scanner(System.in);
       static ArrayList<User>list=new ArrayList<User>();
        Resto r=new Resto();
        OrderService os = new OrderService();
        CartService cs = new CartService();
        public void addUser(){
        	list.add(new User(112,"Shiva",123456789l,new DebitCard(123456779,633,"03-2030"),new CreaditCard(987654321,2010,"04-2028"),new Upi("738830@Shiv")));
        }
public void login() {
    System.out.println("Enter your Id:");
    int uid = sc.nextInt();

    System.out.println("Enter Your Phone:");
    long uphone = sc.nextLong();

    boolean found = false;

    for (User u : list) {

        if (uid == u.id && uphone == u.phone) {

            found = true;
            System.out.println("Login Successful");
                  r.displayResto();
            while (true) {
                System.out.println("Enter 1 For Order Management:");
                System.out.println("Enter 2 for Cart Management:");
                System.out.println("Enter 3 for Resto List:");
                System.out.println("Press 4 to Go to Previous Menu");

                int choice1 = sc.nextInt();

                if (choice1 == 1) {
                    while (true) {
                        System.out.println("Press 1 to Place Order:");
                        System.out.println("Press 2 to Cancel Order:");
                        System.out.println("Press 3 to Display All Orders:");
                        System.out.println("Press 4 for Resto List:");
                        System.out.println("Press 5 to Go to Previous Menu");
                        int choice2 = sc.nextInt();

                        if (choice2 == 1) {
                            if (cs.map.isEmpty()) {
                                System.out.println("Cart Is Empty!");
                            } else {
                                os.placeOrder(cs, u);
                            }
                        } else if (choice2 == 2) {
                            os.deleteOrder();
                        } else if (choice2 == 3) {
                            os.dispalyOrder();
                        }else if(choice2==4){
                        r.displayResto();
                }
                         else if (choice2 == 5) {
                            break;
                        }
                    }

                } else if (choice1 == 2) {
                   // r.diplayItem();

                    while (true) {
                        System.out.println("Press 1 to Add Item to Cart:");
                        System.out.println("Press 2 to Remove Item from Cart:");
                        System.out.println("Press 3 to Display Cart:");
                        System.out.println("Press 4 to Empty Cart:");
                        System.out.println("Press 5 for Resto List:");
                        System.out.println("Press 6 to Go to Previous Menu:");

                        int choice3 = sc.nextInt();

                        if (choice3 == 1) {
                            cs.addCart();
                        } else if (choice3 == 2) {
                            if (cs.map.isEmpty()) {
                                System.out.println("Cart Is Empty!");
                            } else {
                                cs.removeCart();
                            }
                        } else if (choice3 == 3) {
                            if (cs.map.isEmpty()) {
                                System.out.println("Cart Is Empty!");
                            } else {
                                cs.dispalyCart();
                            }
                        } else if (choice3 == 4) {
                            cs.clearCart();}
                            else if(choice3==5){
                        r.displayResto();
                
                        } else if (choice3 == 6) {
                            break;
                        }
                    }

                } 
                else if(choice1==3){
                        r.displayResto();
                }
                else if (choice1 == 4) {
                    return;
                }
            }
        }
         else{
        System.out.println("Invalid User ID or Phone Number!");
    }
    }
}
    public void register(){
        System.out.println("Enter your id");
        int uid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Your Name:");
        String uname=sc.nextLine();
        System.out.println("Enter your Phone:");
        long uphone=sc.nextLong();
        sc.nextLine();
        System.out.println("Please Enter atleast one paynemt Option");
       System.out.println("Enter Debit Card Number");
       long dn=sc.nextLong();
       sc.nextLine();
       System.out.println("Enter Debit Card Cvv");
       int cvv=sc.nextInt();
       sc.nextLine();
       System.out.println("Enter Debit Card Exp Date");
       String exd=sc.nextLine();
       System.out.println("Enter Creadit Card Number");
       long cn= sc.nextLong();
       sc.nextLine();
       System.out.println("Enter Creadit Card Pin");
      int pin=sc.nextInt();
      sc.nextLine();
        System.out.println("Enter Creadit Card Exp Date");
         String expd=sc.nextLine();
        System.out.println("Enter your UpiId:");
       String upi=sc.nextLine();
         list.add(new User(uid,uname,uphone,new DebitCard(dn,cvv,exd),new CreaditCard(cn,pin,expd),new Upi(upi)));
        System.out.println("Register Successfully");
    }
    public void searchItem(){
        System.out.println("Enter Item Name:");
        String name=sc.nextLine();
        if(name.equals(name)){

        }
    }
}
