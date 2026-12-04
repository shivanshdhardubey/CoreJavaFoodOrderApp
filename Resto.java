
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Resto {
    Scanner sc = new Scanner(System.in);
    static ArrayList<RestoService>list=new ArrayList<>();
    public void add1(){
        RestoService r1=new RestoService(1123,"Bikaner");
        RestoService r2=new RestoService(1124,"Haldiram");
        RestoService r3=new RestoService(1156,"MackD");
        RestoService r4=new RestoService(1189,"Chai sutta bar");

        r1.addItem(new Item("Pizza",(double) 230));
               r1.addItem(new Item("Burger",(double) 30));
               r1.addItem(new Item("Pesti",(double) 120));
               r1.addItem(new Item("Cold Cofee",(double) 90));
               r1.addItem(new Item("Chole Bhature",(double) 130));
               r1.addItem(new Item("Special Thali",(double) 1200));
               list.add(r1);
               r2.addItem(new Item("Pizza",(double) 230));
               r2.addItem(new Item("Burger",(double) 30));
               r2.addItem(new Item("Pesti",(double) 120));
               r2.addItem(new Item("Cold Cofee",(double) 90));
               r2.addItem(new Item("Chole Bhature",(double) 130));
               r2.addItem(new Item("Special Thali",(double) 1200));
               list.add(r2);
    }
    public void addResto(){
            System.out.println("Enter RestoId");
            int id=sc.nextInt();
            sc.nextLine();
            System.out.println("Enter RestoName:");
            String name=sc.nextLine();
    RestoService r=new RestoService(id,name);
               System.out.println("Enter how many Item you Want to Add:");
               int n=sc.nextInt();
               sc.nextLine();
               for(int i=0;i<n;i++){
                System.out.println("Enter Item name:");
                String name1=sc.nextLine();
                System.out.println("Enter Item Price:");
                double price=sc.nextDouble();
                    r.addItem(new Item(name1,price));
               }
    }           
    public void removeResto(){

    }
   public void displayResto() {
    System.out.println("Available Restaurants:");
    for (RestoService r : list) {
        System.out.println("Restaurant ID ----> " + r.id);
        System.out.println("Restaurant Name ----> " + r.name);
    }
    System.out.println("Enter Restaurant ID:");
    int n = sc.nextInt();
    sc.nextLine();
    boolean found = false;
    for (RestoService r : list) {
        if (n == r.id) {
            found = true;
            System.out.println("Selected Restaurant: " + r.name);
            System.out.println("Available Items:");
            r.diplayItem();
            break;
        }
    }
    if (!found) {
        System.out.println("Restaurant Not Found!");
    }
}

    /*static HashMap<String, Double> map = new HashMap<String, Double>();
   public void add(){
               map.put("Pizza",(double) 230);
               map.put("Burger",(double) 30);
               map.put("Pesti",(double) 120);
               map.put("Cold Cofee",(double) 90);
               map.put("Chole Bhature",(double) 130);
               map.put("Special Thali",(double) 1200);
    }
    public void addItem() {
        System.out.println("Enter itemName:");
        String name = sc.nextLine();
        System.out.println("Enter Item Price:");
        double price = sc.nextDouble();
        sc.nextLine();
        map.put(name, price);
    }

    public void removeItem() {
        System.out.println("Enter Item name to Remove:");
        String itemName = sc.nextLine();
        if (map.containsKey(itemName)) {
            map.remove(itemName);
        } else {
            System.out.println("No such item found");
        }
    }

    public void displayItem() {
    	for(java.util.Map.Entry<String, Double> e:map.entrySet()){
    		System.out.println("Item Name-->"+e.getKey()+"\tItem Price-->"+e.getValue());
    	}
    }*/
}
