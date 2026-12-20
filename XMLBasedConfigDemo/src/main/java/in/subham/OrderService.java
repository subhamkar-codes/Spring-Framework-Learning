package in.subham;

import in.subham.payment.PaymentService;

public class OrderService {

    private PaymentService paymentService;

    public OrderService(PaymentService paymentService){
        this.paymentService = paymentService;
    }


    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public OrderService(){
        System.out.println("OrderService Created");
    }

    public void placeOrder(){

        paymentService.pay();

        System.out.println("Order Placed");
    }

}
