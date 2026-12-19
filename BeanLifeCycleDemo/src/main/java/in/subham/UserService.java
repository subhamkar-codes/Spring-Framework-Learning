package in.subham;


import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class UserService implements BeanNameAware , ApplicationContextAware {

    public UserService(){
        System.out.println("UserService Constructor Called");
    }

    @Override
    public void setBeanName(String name) {
        System.out.println("Bean Name is " + name);
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        System.out.println("Application Context Name is: "+applicationContext.getClass());
    }
}
