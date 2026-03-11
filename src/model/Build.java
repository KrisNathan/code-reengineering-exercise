package model;

import java.util.ArrayList;
import java.util.List;

public class Build {
	private List<Component> components = new ArrayList<>();

	public void addComponent(Component component) {
		components.add(component);
	}

	public double calculateTotal() {
		double total = 0;

		for (Component c : components) {
			total += c.getPrice();
		}

		return total;
	}

	public double calculateDiscount() {

		double total = calculateTotal();

		if (total > 2000) {
			return total * 0.1;
		}

		return 0;
	}

	public List<Component> getComponents() {
		return components;
	}
}