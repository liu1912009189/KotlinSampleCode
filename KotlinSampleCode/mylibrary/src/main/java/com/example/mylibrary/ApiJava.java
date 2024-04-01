package com.example.mylibrary;


/**
 * Created by liule on 2020/11/16.
 * ----2020/11/16-------liule----xxxxxxxxx--
 * protected 修饰内部类时，只能在当前包及其子类中访问（如果类是非静态的，则须在包内及其子类内可见，静态的类，包内可见）
 * private 修饰类，只能在当前类下访问
 */
 class ApiJava {
    //protected 静态修饰类（成员内部类需要通过实例的方式创建）
    private JavaClass.InnerStaticProtectedClass mInnerClass = new JavaClass.InnerStaticProtectedClass();
    //protected 修饰成员内部类
    private JavaClass.InnerProtectedClass mClass = new JavaClass().new  InnerProtectedClass();
    //private 修饰类
//  private JavaClass.InnerPrivateClass //无法访问
   class d extends JavaClass.InnerStaticProtectedClass{

    }

    public void test(){
//        System.out.println(s);
    }

}
