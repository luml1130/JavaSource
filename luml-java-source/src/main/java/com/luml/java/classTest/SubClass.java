package com.luml.java.classTest;

import com.luml.classTest;

/**
 * 子类可以重写父类的方法，也可以调用父类的方法
 */
public class SubClass extends ParentClass {
    public void subMethod(){
        System.out.println("Sub method called");
    }
    public void parentMethod(){
        super.parentMethod();
        System.out.println("overload Parent method");
    }

    public static void main(String[] args) {
        SubClass subClass = new SubClass();
        subClass.parentMethod();
    }


}
