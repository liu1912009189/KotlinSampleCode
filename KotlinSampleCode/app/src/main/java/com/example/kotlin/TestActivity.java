package com.example.kotlin;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import com.example.kotlin.classAndInterface02.Person1;
import com.example.kotlin.classAndInterface02.Person5;
import com.example.kotlin.classAndInterface02.Person6;
import com.example.kotlin.highOrderFun04.EventManger;
import com.example.kotlin.highOrderFun04.StateManager;
import com.example.kotlin.typeAdvance05.Book;
import com.example.kotlin.typeAdvance05.Config;
import com.example.kotlin.typeAdvance05.Person8;
import com.example.kotlin.typeAdvance05.RouteTypeJava;
import com.example.kotlin.typeAdvance05.RouteTypeSub;
import com.example.kotlin.typeAdvance05.Singleton;
import com.example.kotlin.typeAdvance05.Stu;
import com.example.mylibrary.InternalClass;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by liule on 2020/9/10.
 * ----2020/9/10-------liule----xxxxxxxxx--
 */
public class TestActivity extends AppCompatActivity {


    @RequiresApi(api = Build.VERSION_CODES.R)
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        test2("");
         long a = 3;
         double b = 3.0;
         double c = a + b;
        Person5 person5 = new Person5();
        char ds = '决';
        Person6 person6 = new Person6();
        String gentle = person6.getGentle();
   //     Log.e(this.getClass().getSimpleName(), gentle);

        int[] d = new int[5];
        for (int element : d) {
           // System.out.println(element);
        }
        if("ff"== "s");
        TextView e = new TextView(this);
//        e.setOnClickListener((v)->{
//
//        });
        //java sam
        View.OnTouchListener onTouchListener = (v, s) -> {
            return super.onTouchEvent(s);
        };

        e.setOnTouchListener(onTouchListener);
        //java
        ArrayList<Integer> integers = new ArrayList<>(List.of(1,2,3,4));
//        Iterator<Integer> iterator = integers.iterator();
//        Log.e("test","------------");
//        while(iterator.hasNext()) {
//            Object element$iv = iterator.next();
//            int it = ((Number)element$iv).intValue();
//            if (it != 2) {
//                System.out.println(it);
//                continue;
//            }
//        }
//        Log.e("test","------------");

        integers.forEach((es)->{
            System.out.println(es);
        });
         integers.stream().filter((es) -> es % 2 == 0);

         Runnable runnable = new Runnable() {
             @Override
             public void run() {

             }
         };
        Runnable runnable1 = () -> {//sam

        };
        runnable1.run();


         //java接口 java方法
        EventManger eventManger = new EventManger();
        EventManger.EventLister eventLister = (s) -> {
        };

//        eventManger.s(()->{});//lamba 表达式必须是接口，不能是抽象方法
        eventManger.addEventListener(eventLister);
        //java接口 kotlin方法
        StateManager stateManager = new StateManager();
        stateManager.addEventListener(eventLister);
        stateManager.removeEventListener(eventLister);
        System.out.println(stateManager.getListenerSize());
        //kotlin接口 java方法
        StateManager.StateChangedListener listener = (l)->{};
        eventManger.addStateListener(listener);
        //kotlin接口 kotlin方法
        stateManager.addChangeListener(listener);

        //kotlin构造重载@jvmoverload
        Person8 p = new Person8();
        System.out.println("______"+p.getScore()+"------");
        //java访问kotlin internal成员
        InternalClass test = new InternalClass();
        System.out.println(test.getStr());
//        System.out.println(test.getInterMember());
        new Person1().getTs();


        //Java中访问kotlin中的单例
        Singleton.getX();
        Singleton.INSTANCE.y();
       System.out.println(Singleton.z);
       Singleton.InnerSingleton.INSTANCE.getX();
        String x = Config.D.getP();
        new Config().getZ();
        Config.y();
        Config.getP();
//        String dd = Config.y;
       Config.D.getQ();
//        Config.Inner inner = new Config.Inner();
        //data class
        Book book = new Book(1L,"lule",new Stu(18));
        book.component1();
        //enum
        StateJava stateJava = StateJava.Idle;
        System.out.println(stateJava.name());
        //@intDef
        setRouteTypeJava(RouteTypeSub.BUSY);
//        SerialFormatKt.encodeToHexString()
    }

    enum StateJava{
        Idle,
        Busy
    }

    public static void setRouteTypeJava(@RouteTypeJava int routeType){
        System.out.println(routeType);
    }

    //定义一个函数 函数名：test
    //函数参数：String name
    //当满足条件时，抛出运行时异常
    public static void test3(String name) throws Exception {
        if(name.equals("")){
            throw new Exception("name is empty");
        }
    }
    public static void test2(String name) {
        try {
            test3(name);
        }catch (Exception e){

        }

    }
}


