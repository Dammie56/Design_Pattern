package Designpats.SingletonDesignPattern;

import FactoryDesignPattern.Interface.NotificationChannelInterface;

import java.util.Objects;

public class PhoneRepairer {

//    private static PhoneRepairer instance;

    private static final PhoneRepairer instance = new PhoneRepairer();


    private PhoneRepairer() {

        System.out.println("Phone Repairer is created");
   }
//        public static synchronized PhoneRepairer getInstance(){
//            if (instance == null){
//                instance = new PhoneRepairer();
//            }
//            return instance;
//        }

//    public static PhoneRepairer getInstance(){
//        if(Objects.isNull(instance)){
//            instance = new PhoneRepairer();
//        }
//        return instance;
//    }

    public static PhoneRepairer getInstance() {
        return instance;
    }

        public void phoneOn(String password) {
            System.out.println("phone on your password is " + password);
        }
    }


