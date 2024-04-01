package com.example.kotlin;

import com.example.kotlin.highOrderFun04.AbsClass;
import com.example.kotlin.highOrderFun04.EventManger;
import com.example.kotlin.typeAdvance05.Stu;
import com.example.kotlin.typeAdvance05.json.gson.Person;
import com.example.mylibrary.InternalClass;
import com.google.gson.internal.UnsafeAllocator;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Created by liule on 2020/7/26.
 * ----2020/7/26-------liule----xxxxxxxxx--
 */
public class Test2 {

    public static void main(String[] args){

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
        System.out.println(test.getStr());
//        System.out.println(PersonWithDefaults.class instanceof Class);

    }

    public static class B{
        public void test(){}
    }
}
