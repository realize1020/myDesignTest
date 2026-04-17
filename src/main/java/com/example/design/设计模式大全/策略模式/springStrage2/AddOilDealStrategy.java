package com.example.design.设计模式大全.策略模式.springStrage2;
import org.springframework.stereotype.Component;


import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_FUEL;


/**
 * @ClassName AddOilDealStrategy
 * @Description 加油处理
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class AddOilDealStrategy implements QuesHandleStrategy {


    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_FUEL;
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        // 如果没有关联明细，直接跳过 (保持原逻辑健壮性)
        System.out.println("加油处理逻辑执行...");
        return "加油处理逻辑执行成功";
    }
}
