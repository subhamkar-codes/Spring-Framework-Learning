package in.subham.payments;

import org.springframework.stereotype.Component;

//@Component
public class CardPayment implements PaymentService {
    @Override
    public void pay() {
        System.out.println("Paying via Card");
    }
}
