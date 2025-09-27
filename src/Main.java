import java.sql.SQLOutput;
import java.util.*;

public class Main {

    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;
        System.out.println("What would you like to sell?");
        System.out.println("select item:");
        item = scan.nextLine();
        System.out.println("select the price:");
        price = scan.nextDouble();
        System.out.println("select quantity:");
        quantity = scan.nextInt();

        total = price * quantity;

        System.out.println("the total: " + total + currency + " for " + quantity + " piecces of " + item + ".");
        System.out.println("please proceede to the counter to pay...");





        scan.close();
    }
}

