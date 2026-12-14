package in.subham;

import in.subham.notifications.EmailService;
import in.subham.notifications.NotificationService;

public class OrderService {

    NotificationService notification;


//    public OrderService(NotificationService notification){
//        this.notification = notification;
//    }


    public void setNotification(NotificationService notification) {
        this.notification = notification;
    }


//    public OrderService(){
//
//    }

    public void placeOrder(){
        System.out.println("Order Placed");
        notification.sendNotification();
    }
}
