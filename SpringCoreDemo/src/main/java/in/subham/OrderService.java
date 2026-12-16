package in.subham;

import in.subham.payments.PaymentService;
import org.springframework.stereotype.Component;

//@Component
public class OrderService {

//    @Autowired // --> Field injection
    private final PaymentService paymentService;

  //  @Autowired // --> constructor injection , highly recommended ,  @Autowired is also good if not written
    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }

//    @Autowired --> through Setters , less recommended
//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }

    public void placeOrder(){
        paymentService.pay();
        System.out.println("Order placed");


    }
}
