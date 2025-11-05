import java.util.ArrayList;
import java.util.Scanner;

public class DrinksMenu {
    public static void main(String[] args){
        ArrayList<String> options = new ArrayList<String>();

        Scanner scan = new Scanner(System.in);

        System.out.println("Hvor gammel er du?");

        String input = scan.nextLine();

        int age = Integer.parseInt(input);

        if(age >= 18){
            options.add("Gin & Tonic");
            options.add("Beer");
            options.add("Wine");
            options.add("Vodka");
        } else {
            options.add("Apple Juice");
            options.add("Faxe Kondi");
            options.add("Pepsi");
            options.add("Water");
        }

        for(String drinks : options){
            System.out.println(drinks);
        }

        ArrayList<String> choices = new ArrayList<>();

        System.out.println("Hvor mange drinks vil du bestille?");
        int numberOfDrinks = Integer.parseInt(scan.nextLine());

        while(choices.size() < numberOfDrinks){
            System.out.println("Vælg en drink fra listen");
            String choice = scan.nextLine();
            choices.add(choice);
        }

        for(String chosen : choices){
            System.out.println(chosen);
        }
    }
}
