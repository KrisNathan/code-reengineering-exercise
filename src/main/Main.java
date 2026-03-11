package main;

import java.util.Scanner;
import model.Build;
import model.Component;
import service.BuildService;

public class Main {

	// long method?
	public Main() {
		Scanner sc = new Scanner(System.in);
        Build build = new Build();
        BuildService service = new BuildService(); // dead code

        while(true) {

            System.out.println("\n=== PC BUILD STORE ===");
            System.out.println("1. Add Component");
            System.out.println("2. View Build");
            System.out.println("3. Show Total Price");
            System.out.println("4. Show Discount");
            System.out.println("5. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {

                System.out.print("Component Name: ");
                String name = sc.nextLine();

                System.out.print("Component Type: ");
                String type = sc.nextLine();

                System.out.print("Price: ");
                double price = sc.nextDouble();
                sc.nextLine();

                // inappropriate intimacy: direct assignment, constructor does nothing
                Component component = new Component();
                component.name = name;
                component.type = type;
                component.price = price;

                build.addComponent(component);
                System.out.println("Component Successfully added to database!");
                sc.nextLine();

            }
            else if(choice == 2) {
            	
                for(Component c : build.components) {
                    System.out.println(c.name + " | " + c.type + " | $" + c.price); // inappropriate intimacy
                }
                sc.nextLine();

            }
            else if(choice == 3) {

                double total = 0;

                for(Component c : build.components) { // duplicate code
                    total += c.price;
                }

                System.out.println("Total Price: $" + total);
                sc.nextLine();

            }
            else if(choice == 4) {

                double total = 0;

                for(Component c : build.components) { // duplicate code
                    total += c.price;
                }

                double discount = 0;

                if(total > 2000) {
                    discount = total * 0.1;
                }

                System.out.println("Discount: $" + discount);
                sc.nextLine();
            }
            else if(choice == 5) {
                break;
            }

        }
	}

    public static void main(String[] args) {
    	new Main();
    }

}