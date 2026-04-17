package com.example.design.设计模式大全.策略模式.springStrage2;

/**
 * @ClassName AbstractWorkOrderStrategy
 * @Description 工单抽象模版
 * @Author LiZhiYuan
 * @CreateDate 2026-01-20
 */
public abstract class AbstractWorkOrderStrategy implements QuesHandleStrategy {

    @Override
    public String handle(EamCQuesNotice notice) {
        // 1. 钩子：特定校验
        validate(notice);

        // 2. 模版：构建基础DTO
         buildBaseWorkOrderDto(notice);

        // 3. 钩子：差异化DTO设置 (核心差异点)
        customizeOrder(notice);

        // 4. 模版：调用远程服务
        System.out.println("调用远程服务生成工单...");

        return "工单策略执行完成！";
    }

    /**
     * 钩子方法：子类可重写
     */
    protected void validate(EamCQuesNotice notice) {
    }

    /**
     * 抽象方法：必须由子类实现
     */
    protected abstract void customizeOrder(EamCQuesNotice notice);

    /**
     * 私有复用逻辑：构建基础 DTO
     */
    private void buildBaseWorkOrderDto(EamCQuesNotice notice) {
        System.out.println("基础AddEamMOrderDto构建完成！" );
    }

}
