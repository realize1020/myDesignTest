package com.example.design.设计模式大全.模板方法;

// 父类像"人类"的通用特征
class Human {
    public void speak() {
        System.out.println(getLanguage());
    }
    protected String getLanguage() {
        return "未知语言";
    }
}

// 子类 1：中国人
class Chinese extends Human {
    @Override
    protected String getLanguage() {
        return "中文";
    }
}

// 子类 2：美国人  
class American extends Human {
    @Override
    protected String getLanguage() {
        return "English";
    }
}

class Test{
    public static void main(String[] args) {
        // 测试
        Chinese chinese = new Chinese();
        chinese.speak();  // 输出：中文
        // 虽然 speak() 在 Human 中定义
        // 但 this 是 Chinese，所以调用 Chinese 的 getLanguage()

        American american = new American();
        american.speak(); // 输出：English
        // this 是 American，调用 American 的 getLanguage()
    }
}


