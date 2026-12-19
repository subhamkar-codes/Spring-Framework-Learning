package in.subham;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class CartService /* implements InitializingBean , DisposableBean */   {

    Map<Integer, String> mp;

    public CartService(){
        mp = new HashMap<>();
        System.out.println("CartService Constructor Called");

    }
//    @Override
//    public void afterPropertiesSet() throws Exception {
//        System.out.println("Bean is Ready");
//        mp.put(1 , "Subham");
//        mp.put(2 , "Rohit");
//    }

//    public void Start(){
//        System.out.println("Bean is Ready");
//        mp.put(1 , "Subham");
//        mp.put(2 , "Rohit");
//    }

    @PostConstruct
    public void Start2(){
        System.out.println("Bean is Ready");
        mp.put(1 , "Subham");
        mp.put(2 , "Rohit");
    }

    public void addToCart(){
        System.out.println("Added to Cart");
    }

    public String getValue(int key){
        return mp.get(key);
    }

//    @Override
//    public void destroy() throws Exception {
//        mp.clear();
//        System.out.println("Bean is getting destroyed");
//    }

//    public void stop(){
//           mp.clear();
//        System.out.println("Bean is getting destroyed");
//    }

    @PreDestroy
    public void stop(){
        mp.clear();
        System.out.println("Bean is getting destroyed");
    }
}
