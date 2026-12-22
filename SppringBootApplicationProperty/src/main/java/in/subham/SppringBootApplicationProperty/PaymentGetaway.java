package in.subham.SppringBootApplicationProperty;

import org.springframework.stereotype.Component;

@Component
public class PaymentGetaway {

    private final PaymentProperties paymentProperties;

    public PaymentGetaway(PaymentProperties paymentProperties) {
        this.paymentProperties = paymentProperties;
    }

    public String getType() {
        return paymentProperties.getType();
    }

    public int getRetryCount() {
        return paymentProperties.getRetryCount();
    }

    public int getTimeout() {
        return paymentProperties.getTimeout();
    }

    public boolean isEnabled() {
        return paymentProperties.isEnabled();
    }

    public void print(){
        System.out.println(getType());
        System.out.println(getRetryCount());
        System.out.println(isEnabled());
        System.out.println(getTimeout());

    }



//    @Value("${paymentGateway.type:Paytm}")
//    private String type;
//
//    @Value("${paymentGateway.retryCount:3}")
//    private int retryCount;

//    public PaymentGetaway(@Value("${paymentGateway.type}") String type,
//                          @Value("${paymentGateway.retryCount}")int retryCount) {
//        this.type = type;
//        this.retryCount = retryCount;
//    }

//    public String getType() {
//        return type;
//    }
//
//    public void setType(String type) {
//        this.type = type;
//    }
//
//    public int getRetryCount() {
//        return retryCount;
//    }
//
//    public void setRetryCount(int retryCount) {
//        this.retryCount = retryCount;
//    }

}
