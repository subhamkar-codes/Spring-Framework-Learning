package in.subham.SppringBootApplicationProperty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SppringBootApplicationPropertyApplication {

	public static void main(String[] args) {
		ApplicationContext context =
				SpringApplication.run(SppringBootApplicationPropertyApplication.class, args);

//		PaymentGetaway paymentGetaway = context.getBean(PaymentGetaway.class);
//		PaymentProperties paymentProperties = context.getBean(PaymentProperties.class);

//	paymentGetaway.print();

//		paymentGetaway.setType("GooglePay");
//		paymentGetaway.setRetryCount(5);

//		System.out.println(paymentGetaway.getType());
//		System.out.println(paymentGetaway.getRetryCount());

	}

}
