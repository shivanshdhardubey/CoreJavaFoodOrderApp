import java.util.HashMap;
import java.util.Scanner;

public class OrderService {
    Scanner sc=new Scanner(System.in);
    CartService cs=new CartService();
    Payment p = new Payment();
    Resto r=new Resto();
   static HashMap<String,Double>map=new HashMap<String, Double>();
public void placeOrder(CartService cs,User u) {
       System.out.println("Enter Your Location:");
       String loc=sc.nextLine();
       System.out.println("Enter Your Pin:");
       int pin=sc.nextInt();
       sc.nextLine();
       System.out.println("Enter Your City:");
       String city=sc.nextLine();
         Address ad = new Address(loc,pin,city);
    u.setAddress(ad);
    double grandTotal = 0;
    System.out.println("\n========== ORDER DETAILS ==========");
    for (String name : CartService.map.keySet()) {
        double qty = CartService.map.get(name);
        //double price = Resto.map.get(name);
        double amount=0;
        double price=0;
        for (RestoService resto : Resto.list) {
            System.out.println("Restaurant: " + resto.name);
            for (Item i : resto.list) {
               if(name.equals(i.itemName)){
                 price=i.price;
         amount = price * qty;
         }
    }} System.out.println("Item Name: " + name);
        System.out.println("Item Price: " + price);
        System.out.println("Quantity: " + qty);
        System.out.println("Total Amount: " + amount);
        grandTotal += amount;
        System.out.println(grandTotal);
        map.put(name, qty);
   }
    System.out.println("Grand Total: Rs. " + grandTotal);
     boolean status = p.payment(grandTotal);
           if (status) {
            System.out.println("Order Successfully Placed!");
             cs.clearCart();
             } else {
            System.out.println("Payment Failed!");
             }
}
    public void deleteOrder(){
       
     System.out.println("Enter Item name Which you want to remove:");
     String name=sc.nextLine();   
     if(map.containsKey(name)){
        map.remove(name);
       System.out.println("Order Remove SuccessFul");
     }
     else{
        System.out.println("No such Order Found:");
     }
    }
    public void dispalyOrder(){
         for(java.util.Map.Entry<String, Double> e:map.entrySet()){
        		System.out.println("Item Name-->"+e.getKey()+"\tItem Quantity-->"+e.getValue());
        	}
    }
}
