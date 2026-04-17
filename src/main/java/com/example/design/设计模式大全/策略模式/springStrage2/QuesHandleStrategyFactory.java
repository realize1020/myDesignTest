package com.example.design.设计模式大全.策略模式.springStrage2;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


/**
 * @ClassName QuesHandleStrategyFactory
 * @Description 异常处理策略工厂
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
@AllArgsConstructor//这个注解不能把map集合注入到构造器中，所以需要手动注入
public class QuesHandleStrategyFactory {

//    @Autowired//如果使用的是autiwired注解的话，注入的时候会把所有实现了QuesHandleStrategy接口的类注入到这个map集合中，key是开头小写的驼峰命名的类名，value是对应的实现类对象。缺点就是这样定义的map集合的key是固定的，必须是开头小写的驼峰命名的类名，如果类名发生变化了，那么这个key只能是类名，这样就不够灵活了。
//    private Map<String, QuesHandleStrategy> strategyMap = new ConcurrentHashMap<>();

    private final Map<String, QuesHandleStrategy> strategyMap = new ConcurrentHashMap<>();

    /**
     * 手动构造器注入：Spring 会自动注入所有 QuesDealHandler 的实现类，key可以自己定义，灵活性更高，但需要手动维护映射关系
     */
//    public QuesHandleStrategyFactory(List<QuesHandleStrategy> handlers) {
//        for (QuesHandleStrategy handler : handlers) {
//            strategyMap.put(handler.getDealType(), handler);
//        }
//
//    }

    /**
     * 获取策略，包含异常处理
     */
    public QuesHandleStrategy getHandler(String dealType) {
        QuesHandleStrategy handler = strategyMap.get(dealType);
        if (handler == null) {
            throw new RuntimeException("未找到对应的处理策略: " + dealType);
        }
        return handler;
    }
}
