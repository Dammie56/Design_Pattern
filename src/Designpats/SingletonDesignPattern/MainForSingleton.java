import Designpats.SingletonDesignPattern.PhoneRepairer;
import Designpats.SingletonDesignPattern.PhoneRepairerUsingEnum;

void main() throws Exception {



    //This is the Reflection API for the EnumSingleton
//    Constructor<?>[] enumConstructors = PhoneRepairerUsingEnum.class.getDeclaredConstructors();
//    Constructor<?> constructor = enumConstructors[0];
//    constructor.setAccessible(true);
//    var enumObject =  constructor.newInstance();
//    var enumObjectDirect = PhoneRepairerUsingEnum.INSTANCE;
//    System.out.println(enumObjectDirect.hashCode());
//    System.out.println(enumObjectDirect.hashCode());


    Constructor<?>[] constructors = PhoneRepairer.class.getDeclaredConstructors();
    Constructor<?> constructor = constructors[0];
    constructor.setAccessible(true);
    var object =constructor.newInstance(); //this is you creating a new instanch which breaks singleton
    var phoneRepairer= PhoneRepairer.getInstance();
    System.out.println(object.hashCode());
    System.out.println(phoneRepairer.hashCode());

}

