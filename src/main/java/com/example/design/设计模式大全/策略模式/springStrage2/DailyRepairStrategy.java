package com.example.design.设计模式大全.策略模式.springStrage2;

import org.springframework.stereotype.Component;

import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_DAILY;

/**
 * @ClassName DailyRepairStrategy
 * @Description 日常维修
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class DailyRepairStrategy extends AbstractWorkOrderStrategy {
    @Override
    protected void customizeOrder(EamCQuesNotice notice) {
        System.out.println("工单日常维修策略自定义逻辑");
    }

    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_DAILY;
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        System.out.println("工单日常维修策略执行...");
        return "工单日常维修策略执行成功！";
    }
}
