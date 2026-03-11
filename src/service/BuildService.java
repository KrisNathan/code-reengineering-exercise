package service;

import model.Build;
import model.Component;

public class BuildService {

    public double calculateTotal(Build build) {

        double total = 0;

        for(Component c : build.components) { // duplicate code
            total += c.price; // inappropriate intimacy?
        }

        return total;
    }

    public double calculateDiscount(Build build) {

        double total = 0;

        for(Component c : build.components) { // duplicate code
            total += c.price;
        }

        if(total > 2000) {
            return total * 0.1;
        }

        return 0;
    }
    
    public void printBuild(Build build) {

        System.out.println("=== PC BUILD COMPONENTS ===");

        for(Component c : build.components) {
            System.out.println(c.name + " | " + c.type + " | $" + c.price);
        }
        
        
    }

}