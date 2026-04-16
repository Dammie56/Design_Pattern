package FactoryDesignPattern.Class;

import FactoryDesignPattern.Interface.OS;

public class Andriod implements OS {
    @Override
    public void spec() {
        System.out.println("The most powerful operating system");
    }
}
