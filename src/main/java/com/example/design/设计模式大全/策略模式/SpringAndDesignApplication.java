package com.example.design.设计模式大全.策略模式;

import com.example.design.source.springsource.扩展点ApplicaionListener.MyApplicationListener;
import com.example.design.设计模式大全.策略模式.commonStrage.User;
import com.example.design.设计模式大全.策略模式.springStrage.StrategyFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.ApplicationEvent;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class,
//                                    NacosConfigAutoConfiguration.class,
//                                    NacosDiscoveryAutoConfiguration.class
})
public class SpringAndDesignApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAndDesignApplication.class, args);
        AnnotationConfigApplicationContext applicationContext  = new AnnotationConfigApplicationContext(MyApplicationListener.class);
        //发布事件；
        applicationContext.publishEvent(new ApplicationEvent(new String("我发布的事件")) {});
        applicationContext.close();

        //***********spring策略模式**********************************
        User user =new User();
        user.setUserType(1);
        System.out.println("打折之后，费用为："+charge(user));
        //***********spring策略模式**********************************
    }

    /**
     * spring策略模式
     * 这样当有新的user_type及价格计算方式出现时，
     * 只需要实现PriceStrategy接口并在对应的实现类上面加入@Component和@UserTypeAnnotation注解即可，无需修改业务代码 !
     * @param user
     * @return
     */
    public static double charge(User user){

        double cost = 100.0;
        return StrategyFactory.getPriceStrategyByUserType(user.getUserType()).calculatePrice(cost);
    }

}
