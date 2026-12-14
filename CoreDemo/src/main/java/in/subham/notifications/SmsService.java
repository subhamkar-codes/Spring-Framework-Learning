package in.subham.notifications;

public class SmsService implements NotificationService{

    @Override
    public void sendNotification(){
        System.out.println("Sms Notification Send");
    }
}
