package service;

import model.Build;
import model.Component;

public class BuildService {
	public void printBuild(Build build) {
		System.out.println("=== PC BUILD COMPONENTS ===");

		for (Component c : build.getComponents()) {
			System.out.println(c.toString());
		}
	}

}