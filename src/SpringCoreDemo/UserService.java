package SpringCoreDemo;

public class UserService {
    private NotificationService notificationService;
    public UserService(NotificationService notificationService){
        this.notificationService=notificationService;
    }
    public void message(){
        notificationService.sendMessage();
        System.out.println("in message send message");
    }

}
