package practice.factory;

public class EmailNotificaiton implements Notification {

    @Override
    public void notifyUser() {
        System.out.print("Email notification");
    }
}
