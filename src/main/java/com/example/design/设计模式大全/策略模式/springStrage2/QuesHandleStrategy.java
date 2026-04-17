package com.example.design.设计模式大全.策略模式.springStrage2;

import org.springframework.stereotype.Component;

/**
 * @ClassName QuesHandleStrategy
 * @Description 策略接口：定义异常处理的行为
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public interface QuesHandleStrategy {
    /**
     * 获取该处理器支持的业务类型（对应数据库字典值）
     */
    String getDealType();

    /**
     * 执行业务逻辑
     *
     * @param notice 异常单据
     * @return 处理后的目标状态 (例如：PROCESSING, FINISH)
     */
    String handle(EamCQuesNotice notice);
}
