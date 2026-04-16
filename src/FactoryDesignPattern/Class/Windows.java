package FactoryDesignPattern.Class;

import FactoryDesignPattern.Interface.OS;

public class Windows implements OS {
    @Override
    public void spec() {
        System.out.println("Going into extinction");
    }
}
