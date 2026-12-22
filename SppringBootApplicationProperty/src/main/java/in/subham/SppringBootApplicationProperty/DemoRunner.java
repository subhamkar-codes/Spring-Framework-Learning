package in.subham.SppringBootApplicationProperty;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements ApplicationRunner {

    private PaymentGetaway paymentGetaway;

    public DemoRunner(PaymentGetaway paymentGetaway) {
        this.paymentGetaway = paymentGetaway;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        paymentGetaway.print();
    }
}
