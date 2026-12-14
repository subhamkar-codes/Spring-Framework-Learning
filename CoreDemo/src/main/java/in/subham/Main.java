package in.subham;

import in.subham.notifications.EmailService;
import in.subham.notifications.NotificationService;

public class Main {
    static void main() {

        NotificationService notification = new EmailService();
//        OrderService order = new OrderService(notification);


        OrderService order = new OrderService();
        order.setNotification(notification);
        order.placeOrder();
    }
}


// IOC ->>