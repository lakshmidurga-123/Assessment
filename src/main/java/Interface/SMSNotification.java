package Interface;

public class SMSNotification implements Notification{
    @Override
    public void notifyUser() {
        System.out.println("Sending the SMS notification");
    }

}
