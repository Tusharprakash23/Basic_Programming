package SpringCoreDemo;

public class SMSNotification implements NotificationService{
    @Override
    public void sendMessage() {
        System.out.println("SMS SENT");
    }
}
