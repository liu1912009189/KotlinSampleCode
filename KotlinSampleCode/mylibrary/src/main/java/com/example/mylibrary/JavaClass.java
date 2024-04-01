package com.example.mylibrary;

import com.example.mylibrary.interfaces.JavaInterface;

/**
 * Created by liule on 1/13/24.
 * ----1/13/24-------liule----xxxxxxxxx--
 * java 中类或接口只能是public 或默认（即包内可见），内部类（成员内部类，静态内部类）可以用private ，protected来修饰
 */
public class JavaClass implements JavaInterface {
    protected int s;
    @Override
    public void publicMethod() {
        
    }

    protected String protectedMember = "";

    protected static class InnerStaticProtectedClass{
        private String privateMember = "";
    }

    protected  class InnerProtectedClass{
        private String privateMember = "";
    }

    private  class InnerPrivateClass{

    }



}
