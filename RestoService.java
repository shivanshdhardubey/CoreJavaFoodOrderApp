import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class RestoService {
    Scanner sc=new Scanner(System.in);
    CartService cs=new CartService();
    int id;
    Resto r=new Resto();
    String name;
    RestoService(int id,String name){
        this.id=id;
        this.name=name;
    }
        static List<Item>list = new ArrayList<>();
   public void add(){
    }
    public void addItem(Item i) {
       // System.out.println("Enter itemName:");
       // String name = sc.nextLine();
       // System.out.println("Enter Item Price:");
       // double price = sc.nextDouble();
        //sc.nextLine();
        list.add(i);
    }
    public void diplayItem(){
        for (Item i : list) {
            System.out.println("Item Nmame--->"+i.itemName+"Price--->"+i.price);
        }
        System.out.println("Enter 1 for Add to Cart");
        System.out.println("Enter 2 For Previous menu:");
        int n=sc.nextInt();
        sc.nextLine();
        switch (n) {
            case 1:
                cs.addCart();
                break;
            case 2:
                r.displayResto();
                break;
            default:
                break;
        }
    }
}
