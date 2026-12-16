package in.subham;


import in.subham.payments.CardPayment;
import in.subham.payments.PaymentService;
import in.subham.payments.UpiPayment;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("in.subham")
public class AppConfig {

    @Bean
    public User creatUser(){
        return new User("Subham" , 20);
    }

    @Bean
    public PaymentService creatCardPayment(){
        return new CardPayment();
    }

    @Bean
    @Primary
    public PaymentService creatUpiPayment(){
        return new UpiPayment();
    }

    @Bean
    public OrderService creatOrderService(PaymentService paymentService){
        return new OrderService(paymentService);
    }

}
