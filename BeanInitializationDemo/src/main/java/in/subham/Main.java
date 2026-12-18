package in.subham;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main() {

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order = context.getBean(OrderService.class);
//        PaymentService payment = context.getBean(PaymentService.class);

        System.out.println();
        System.out.println("Payment Service Not Started yet");
        System.out.println();

        order.placeOrder();

    }
}
