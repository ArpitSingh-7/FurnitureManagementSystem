import java.util.Scanner;
import java.util.*;

public class FurnitureApp {
    public static void main() throws InvalidOrderException {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter order id");
        int orderid = sc.nextInt();
        sc.useDelimiter("\n"); // Change delimiter to newline
        System.out.println("enter furniture type");
        String furn_type = sc.next();
        System.out.println("enter quantity");
        int qty = sc.nextInt();
        System.out.println("enter total amount");
        double tamt = sc.nextDouble();
        sc.useDelimiter("\n");
        System.out.println("enter payment mode");
        String payment_mode = sc.next();

        if(furn_type.toLowerCase().equals("chair")){
            sc.useDelimiter("\n");
            System.out.println("enter chair type");
            String chair_type=sc.next();
            sc.useDelimiter("\n");
            System.out.println("enter purpose");
            String purpose = sc.next();
            System.out.println("enter rate");
            double rate = sc.nextDouble();
            if(!chair_type.toLowerCase().equals("wood") && !chair_type.toLowerCase().equals("steel")&& !chair_type.toLowerCase().equals("plastic")){
                throw new InvalidOrderException("invalid chair type");
            }
            Chair ch = new Chair(orderid,furn_type,qty,tamt,payment_mode,chair_type,purpose,rate);
            ch.displayFurniture();

        }else if(furn_type.toLowerCase().equals("cot")){
            sc.useDelimiter("\n");
            System.out.println("enter cot type");
            String cot_type=sc.next();
            System.out.println("enter capacity");
            int cap = sc.nextInt();
            System.out.println("enter rate");
            double rate = sc.nextDouble();
            Cot co= new Cot(orderid,furn_type,qty,tamt,payment_mode,cot_type,cap,rate);
            co.displayFurniture();
        }else{
            throw new InvalidOrderException("invalid furniture type");
        }


    }
}
