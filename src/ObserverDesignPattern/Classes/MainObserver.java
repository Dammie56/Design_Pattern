import ObserverDesignPattern.Classes.EmailService;
import ObserverDesignPattern.Classes.MobileApp;
import ObserverDesignPattern.Service.NotificationService;
import ObserverDesignPattern.Interface.Observer;

void main (){
    NotificationService service = new NotificationService();

    Observer user1 = new EmailService("Damilola");
    Observer user2 = new MobileApp("Esther");

    service.subscribe(user1);
    service.subscribe(user2);

    service.setMessage("New fraud alert detected!");
}
