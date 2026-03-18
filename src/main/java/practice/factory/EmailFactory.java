package practice.factory;

public class EmailFactory implements NotificationFactory {

    @Override
    public Notification createNotification() {
        return new EmailNotificaiton();
    }
}
