import Designpats.SingletonDesignPattern.PhoneRepairer;
import Designpats.SingletonDesignPattern.PhoneRepairerUsingEnum;
import Designpats.classes.User;
import FactoryDesignPattern.Class.Andriod;
import FactoryDesignPattern.Class.OperatingSystemFactory;
import FactoryDesignPattern.Interface.OS;
import StrategyDesignPattern.Classes.Duck;
import StrategyDesignPattern.Classes.FlyRocketPowered;
import StrategyDesignPattern.Classes.MallardDuck;
import StrategyDesignPattern.Classes.ModelDuck;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() throws Exception{
//    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
//    // to see how IntelliJ IDEA suggests fixing it.
//    IO.println(String.format("Hello and welcome!"));
//
//    for (int i = 1; i <= 5; i++) {
//        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//        IO.println("i = " + i);


   /* Duck mullard = new MallardDuck();
    mullard.performFly();
    mullard.performQuack();


    Duck model = new ModelDuck();
    model.performFly();

    model.setFlyBehaviour(new FlyRocketPowered());

    model.performFly();


    OS obs = new Andriod();
    obs.spec();


    OperatingSystemFactory osf = new OperatingSystemFactory();
    OS os = osf.getinstance("");
    os.spec();*/



//    User user = new User("Oluwadamilola", 23);
//
//    user.sayHello();

//    PhoneRepairer repairer1 = PhoneRepairer.getInstance();
//    PhoneRepairer repairer2 = PhoneRepairer.getInstance();
//    PhoneRepairer repairer3 = PhoneRepairer.getInstance();
//
//    repairer1.phoneOn("1234");
//
//    // Check if both instances are the same
//    System.out.println(repairer1 == repairer2); // should print true
//    System.out.println(repairer1 == repairer3);

    Constructor<?>[] enumConstructors = PhoneRepairerUsingEnum.class.getDeclaredConstructors();
    Constructor<?> constructor = enumConstructors[0];
    constructor.setAccessible(true);
    var enumObject =  constructor.newInstance();
    var enumObjectDirect = PhoneRepairerUsingEnum.INSTANCE;
    System.out.println(enumObjectDirect.hashCode());
    System.out.println(enumObjectDirect.hashCode());

    }

