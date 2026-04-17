package com.example.design.设计模式大全.策略模式.springStrage2;

import cn.hutool.core.util.ObjectUtil;

import org.springframework.stereotype.Component;

import static com.example.design.设计模式大全.策略模式.springStrage2.DealConstant.QUES_DEAL_TYPE_DEAL_IMMEDIATELY;


/**
 * @ClassName ImmediateDealStrateegy
 * @Description 立即处理
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
@Component
public class ImmediateDealStrategy extends AbstractWorkOrderStrategy {


    @Override
    public String getDealType() {
        return QUES_DEAL_TYPE_DEAL_IMMEDIATELY;
    }

    @Override
    protected void validate(EamCQuesNotice notice) {
        if (ObjectUtil.isNull(notice.getFrepairDeptId()) || ObjectUtil.isNull(notice.getFrepairChargeUserId())) {
            throw new RuntimeException("立即处理时检修人员信息必填!");
        }
    }

    @Override
    protected void customizeOrder(EamCQuesNotice notice) {
        System.out.println("立即处理策略自定义处理逻辑");
    }

    @Override
    public String handle(EamCQuesNotice notice) {
        System.out.println("立即处理策略执行...");
        return "立即处理策略执行成功！";
    }
}
