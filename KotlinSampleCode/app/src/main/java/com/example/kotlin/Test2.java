package com.example.kotlin;

import com.example.kotlin.bean.DataK;
import com.example.kotlin.highOrderFun04.AbsClass;
import com.example.kotlin.highOrderFun04.EventManger;
import com.example.kotlin.highOrderFun04.Stu;
import com.example.kotlin.typeAdvance05.Config;
import com.example.kotlin.typeAdvance05.EnumJava;
import com.example.kotlin.typeAdvance05.json.gson.Person;
import com.example.mylibrary.InternalClass;
import com.example.mylibrary.KotlinClassKt;
import com.google.gson.internal.UnsafeAllocator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.BiPredicate;
import java.util.function.Function;

/**
 * Created by liule on 2020/7/26.
 * ----2020/7/26-------liule----xxxxxxxxx--
 */
public class Test2 {

    public static void main(String[] args){
        //128 装箱陷阱
        Integer x = 128;//Integer.valueof()会自动装箱
        Integer y = 128;
        System.out.println(x == y);

        DataK dataK = new DataK();
        String name = dataK.getName();
        System.out.println(name.length());

        EventManger eventManger = new EventManger();
        EventManger.EventLister a = (e)->{};
        eventManger.addEventListener(a);
        eventManger.removeEventListner(a);
        System.out.println("count " +eventManger.getCount());

        ArrayList<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);
        integers.add(3);
        integers.add(4);
        Iterator<Integer> iterator = integers.iterator();
        while(iterator.hasNext()) {
            Object element$iv = iterator.next();
            int it = ((Number)element$iv).intValue();
            if (it != 2) {
                System.out.println(it);
                continue;
            }
        }
        try {
            Stu.class.newInstance();
            Person person = UnsafeAllocator.create().newInstance(Person.class);
            System.out.println(person.toString());
        } catch (IllegalAccessException illegalAccessException) {
            illegalAccessException.printStackTrace();
        } catch (InstantiationException instantiationException) {
            instantiationException.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
        AbsClass absClass = new AbsClass() {
            @Override
            public void test() {

            }
        };
        InternalClass test = new InternalClass();
        System.out.println(test.s);
        System.out.println(KotlinClassKt.getTopInternalMemner());
//        System.out.println(PersonWithDefaults.class instanceof Class);
        String x1 = Config.D.getP();
        System.out.println(x1);
        String enumJava = EnumJava.BUZY.name();
        System.out.println(enumJava);

//        TestActivity.StateJava stateJava = TestActivity.StateJava.Idle;
//        System.out.println(stateJava.name());
        //@intDef
//        TestActivity.setRouteTypeJava(RouteTypeSub.BUSY);
        System.out.println(Stu.class instanceof Object);
//        test();
// Lambda 表达式
        Function<Integer, Double> squareLambda = s -> Math.sqrt(s);
        // Lambda 表达式
        BiPredicate<String, String> equalsLambda = (s, b) -> a.equals(b);
// 方法引用
        BiPredicate<String, String> equalsRef = String::equals;

    }

    public static class B{
        public void test(){}
    }

    public static void test() throws Exception{
        throw new RuntimeException("");
    }
}



