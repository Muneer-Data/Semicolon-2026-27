import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
      
        Scanner input = new Scanner(System.in);
        System.out.print("Number of People: ");
        int people = input.nextInt();
        input.nextLine();
      
        System.out.print("Pizza type (Sapa size/Small Money/Big boys/Odogwu): ");
        String type = input.nextLine().toLowerCase();
        
        int slices = 0, price = 0;
        if(type.contains("sapa")) { slices = 4; price = 2500; }
        else if(type.contains("small")) { slices = 6; price = 2900; }
        else if(type.contains("big")) { slices = 8; price = 4000; }
        else if(type.contains("odogwu")) { slices = 12; price = 5200; }
        
        PizzaWahala p = new PizzaWahala();
        int boxes = p.calculateBoxes(people, slices);
        System.out.println("Number of boxes of pizza to buy = " + boxes + " boxes");
        System.out.println("Number left over slices after serving = " + p.calculateLeftover(people, slices) + " slices");
        System.out.println("Price = " + p.calculatePrice(boxes, price));
    }
}
