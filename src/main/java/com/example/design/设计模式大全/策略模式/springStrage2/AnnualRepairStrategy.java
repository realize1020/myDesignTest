package com.example.design.设计模式大全.策略模式.springStrage2;


import org.springframework.stereotype.Component;

import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_YEAR_REPAIR;

/**
 * @ClassName AnnualRepairStrategy
 * @Description 年修
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class AnnualRepairStrategy extends AbstractWorkOrderStrategy {
    @Override
    protected void customizeOrder(EamCQuesNotice notice) {
        System.out.println("工单年修策略自定义处理逻辑");
    }

    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_YEAR_REPAIR;
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        System.out.println("工单年修策略执行...");
        return "工单年修策略执行成功！";
    }
}
