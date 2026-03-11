package model;

import java.util.ArrayList;
import java.util.List;

public class Build {

    public List<Component> components = new ArrayList<>();

    public void addComponent(Component component) {
        components.add(component);
    }

}