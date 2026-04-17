package com.example.design.设计模式大全.策略模式.springStrage2;

import org.springframework.stereotype.Component;

import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_SCHEDULED;


/**
 * @ClassName ScheduledRepairStrategy
 * @Description 周期维修
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class ScheduledRepairStrategy extends AbstractWorkOrderStrategy {
    @Override
    protected void customizeOrder(EamCQuesNotice notice) {
        System.out.println("工单周期维修自定义处理");
    }

    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_SCHEDULED;
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        System.out.println("工单周期维修策略");
        return "工单周期维修成功！";
    }
}
