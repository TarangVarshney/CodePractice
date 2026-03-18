package practice.factory;

public class DemoFactory {
    public static void main(String[] args) {
        NotificationFactory f1 = new EmailFactory();
        f1.createNotification().notifyUser();
    }
}
