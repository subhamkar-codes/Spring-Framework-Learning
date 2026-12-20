package in.subham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    static void main() {
        ApplicationContext context = new ClassPathXmlApplicationContext("AppConfig.xml");

//          Get Bean by type
//        OrderService orderService = context.getBean(OrderService.class);

//        Get Bean by id
//        OrderService orderService = (OrderService) context.getBean("orderService");


//        PaymentService paymentService =
//                context.getBean("paymentService", PaymentService.class);
//        paymentService.pay();

        OrderService orderService =
                context.getBean("orderService" , OrderService.class);

        orderService.placeOrder();

        UserService user = context.getBean(UserService.class);
        System.out.println(user.getUsernames());


    }
}
