package main;

import java.util.Scanner;
import model.Build;
import model.Component;
import service.BuildService;

public class Main {
	private Scanner sc;
	private Build build;
	private BuildService buildService;

	private void printMenu() {
		System.out.println("\n=== PC BUILD STORE ===");
		System.out.println("1. Add Component");
		System.out.println("2. View Build");
		System.out.println("3. Show Total Price");
		System.out.println("4. Show Discount");
		System.out.println("5. Exit");
		System.out.print("Choose: ");
	}

	private void addComponent() {
		System.out.print("Component Name: ");
		String name = sc.nextLine();

		System.out.print("Component Type: ");
		String type = sc.nextLine();

		System.out.print("Price: ");
		double price = sc.nextDouble();
		sc.nextLine();

		Component component = new Component(name, type, price);

		build.addComponent(component);
		System.out.println("Component Successfully added to database!");
	}

	private void viewBuild() {
		buildService.printBuild(build);
	}

	private void showTotalPrice() {
		double total = build.calculateTotal();

		System.out.println("Total Price: $" + total);
	}

	private void showDiscount() {
		double discount = build.calculateDiscount();

		System.out.println("Discount: $" + discount);
	}

	public Main() {
		sc = new Scanner(System.in);
		build = new Build();
		buildService = new BuildService();

		while (true) {
			printMenu();

			int choice = sc.nextInt();
			sc.nextLine();

			if (choice == 1) {
				addComponent();
			} else if (choice == 2) {
				viewBuild();
			} else if (choice == 3) {
				showTotalPrice();
			} else if (choice == 4) {
				showDiscount();
			} else if (choice == 5) {
				break;
			}

			sc.nextLine();

		}
	}

	public static void main(String[] args) {
		new Main();
	}
}