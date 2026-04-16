package FactoryDesignPattern.Class;

import FactoryDesignPattern.Interface.OS;

public class OperatingSystemFactory {
    public OS getinstance(String str){
        if(str.equals("Open"))
            return new Andriod();
        else if (str.equals("Closed")) {
            return new IOS();
        }
        else
            return new Windows();
    }
}
