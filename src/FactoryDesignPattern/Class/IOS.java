package FactoryDesignPattern.Class;

import FactoryDesignPattern.Interface.OS;

public class IOS implements OS {
    @Override
    public void spec() {
        System.out.println("Most secured OS");
    }
}
