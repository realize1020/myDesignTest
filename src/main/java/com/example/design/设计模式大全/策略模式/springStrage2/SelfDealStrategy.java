package com.example.design.设计模式大全.策略模式.springStrage2;

import cn.hutool.extra.spring.SpringUtil;
import org.springframework.stereotype.Component;

import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_SELF;

/**
 * @ClassName SelfDealStrategy
 * @Description 自行处理
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class SelfDealStrategy implements QuesHandleStrategy {

    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_SELF;
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        System.out.println("自行处理策略");
        return "自行处理成功！";
    }
}
