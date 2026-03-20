package SpringCoreDemo;

public class EmailNotification {
    static void main(String[] args) {
        NotificationService notificationService=new SMSNotification();
        UserService userService=new UserService(notificationService);
        userService.message();;
    }
}
