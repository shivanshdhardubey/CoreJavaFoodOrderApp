
import java.util.HashMap;
import java.util.Scanner;

public class CartService {
      Scanner sc=new Scanner(System.in);
     static double total;
     static double count;
   static  HashMap<String,Double>map=new HashMap<String, Double>();
    public void addCart(){
        System.out.println("Enter Item Name:");
        String name=sc.nextLine();
        System.out.println("Enter Order Quantity:");
        double qty=sc.nextDouble();
        sc.nextLine();
        //total=Resto.map.get(name)*qty;
        double price;
        for (RestoService resto : Resto.list) {
            for (Item i : resto.list) {
               if(name.equals(i.itemName)){
                  price=i.price;
        total=price*qty;
       
        count=qty;
               }}}  map.put(name,map.getOrDefault(name,0.0)+qty);
               System.out.println("Total Price of Item in Cart"+total);
    }
    public void removeCart(){
     System.out.println("Enter Item name Which you want to remove:");
     String name=sc.nextLine();   
     if(map.containsKey(name)){
        map.remove(name);
     }
     else{
        System.out.println("No such Order Found:");
     }
    }
    public void dispalyCart(){
    	
            for(java.util.Map.Entry<String, Double> e:map.entrySet()){
        		System.out.println("Item Name-->"+e.getKey()+"\tItem Quantity-->"+e.getValue());
        	}
    }
     public void clearCart() {
        map.clear();
    }
}
