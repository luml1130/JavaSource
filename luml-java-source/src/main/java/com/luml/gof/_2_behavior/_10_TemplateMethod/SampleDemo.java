package com.luml.gof._2_behavior._10_TemplateMethod;

/**
 * 简单的模版模式
 * 为所有方法加上统一的日志
 */
interface DINode {
    void processWithLogging();
}
class noAbstractSubClass implements DINode {
    @Override
    public void processWithLogging() {
        System.out.println("process with logging");
        process();
    }
    //如果子类没有重写这个方法 则走父类的这个方法
    public void process(){
        System.out.println("noAbstractSubClass Processing...");
    }
}

class subClass extends noAbstractSubClass {
    @Override
    public void process(){
        System.out.println("sub process...");
    }
}

class subClass2 extends noAbstractSubClass {
}


public class SampleDemo {
    public static void main(String[] args) {
        subClass obj = new subClass();
        obj.processWithLogging();

        subClass2 obj2 = new subClass2();
        obj2.processWithLogging();
    }
}
